package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ProyectoTaller1.ProyectoTaller2026.model.dto.*;
import com.ProyectoTaller1.ProyectoTaller2026.model.*;
import com.ProyectoTaller1.ProyectoTaller2026.repository.*;

@Service
public class DevolucionesService {

    @Autowired private MprestamoRepo prestamoRepo;
    @Autowired private DprestamoRepo detalleRepo;
    @Autowired private MdevolRepo mdevolRepo;
    @Autowired private DdevolRepo ddevolRepo;
    @Autowired private EjemplaresRepo ejemplaresRepo;
    @Autowired private UsuarioRepo usuarioRepo;

    @Transactional(readOnly = true)
    public List<DevolPrestamoDTO> listarPrestamos() {
        Map<Integer, List<Integer>> inventarios = new HashMap<>();
        Set<Integer> conPendientes = new HashSet<>();
        for (Object[] r : detalleRepo.pares()) {
            int codp = (Integer) r[0];
            inventarios.computeIfAbsent(codp, k -> new ArrayList<>()).add((Integer) r[1]);
            if ((Integer) r[2] == 1) conPendientes.add(codp);
        }
        List<DevolPrestamoDTO> res = new ArrayList<>();
        for (PrestamoDTO p : prestamoRepo.listarTodos()) {
            if (p.estado() != 1) continue;
            res.add(new DevolPrestamoDTO(p.codp(), p.fecha(), p.fini(), p.ffin(), p.tipopres(),
                    p.ci(), p.nombre(), p.ap(), p.am(),
                    conPendientes.contains(p.codp()),
                    inventarios.getOrDefault(p.codp(), List.of())));
        }
        return res;
    }

    @Transactional
    public ResponseEntity<String> guardarDevolucion(DevolucionRequest r) {
        if (r.codinvs() == null || r.codinvs().isEmpty()) {
            return error(HttpStatus.BAD_REQUEST, "Seleccione al menos un ejemplar a devolver.");
        }
        Optional<MprestamoModel> prestamo = prestamoRepo.findById(r.codp());
        if (prestamo.isEmpty()) return error(HttpStatus.NOT_FOUND, "El préstamo no existe.");
        Optional<UsuarioModel> usuario = usuarioRepo.findById(r.login());
        if (usuario.isEmpty()) return error(HttpStatus.BAD_REQUEST, "El usuario no existe.");

        // Validar todo antes de guardar
        List<DprestamoModel> detalles = new ArrayList<>();
        for (Integer codinv : new LinkedHashSet<>(r.codinvs())) {
            DprestamoModelPk pk = new DprestamoModelPk();
            pk.setCodp(r.codp());
            pk.setCodinv(codinv);
            Optional<DprestamoModel> d = detalleRepo.findById(pk);
            if (d.isEmpty()) {
                return error(HttpStatus.NOT_FOUND, "El ejemplar " + codinv + " no pertenece al préstamo.");
            }
            if (d.get().getEstado() != 1) {
                return error(HttpStatus.CONFLICT, "El ejemplar " + codinv + " ya fue devuelto.");
            }
            detalles.add(d.get());
        }

        MdevolModel m = new MdevolModel();
        m.setCodd(mdevolRepo.siguienteCodd());
        m.setFecha(LocalDate.now());
        m.setEstado(1);
        m.setUsuario(usuario.get());
        m.setMprestamo(prestamo.get());
        mdevolRepo.save(m);

        for (DprestamoModel d : detalles) {
            DdevolModelPk pk = new DdevolModelPk();
            pk.setCodd(m.getCodd());
            pk.setCodinv(d.getId().getCodinv());

            DdevolModel dd = new DdevolModel();
            dd.setId(pk);
            dd.setMdevol(m);
            dd.setEjemplar(d.getEjemplar());
            ddevolRepo.save(dd);

            d.setEstado(0);                         // devuelto
            detalleRepo.save(d);

            EjemplaresModel e = d.getEjemplar();    // vuelve a estar disponible
            e.setDisponible(1);
            ejemplaresRepo.save(e);
        }
        return ResponseEntity.ok("Devolución registrada correctamente.");
    }
    
    @Transactional(readOnly = true)
    public List<AnularDevolDTO> listarDevoluciones() { return mdevolRepo.listarDevoluciones(); }

    @Transactional(readOnly = true)
    public List<DetalleDevolDTO> detalleDevolucion(int codd) { return ddevolRepo.detalle(codd); }

    @Transactional
    public ResponseEntity<String> anular(int codd) {
        Optional<MdevolModel> opt = mdevolRepo.findById(codd);
        if (opt.isEmpty()) return error(HttpStatus.NOT_FOUND, "La devolución no existe.");
        MdevolModel m = opt.get();
        List<DdevolModel> detalles = ddevolRepo.porCodd(codd);

        List<DprestamoModel> prestamos = new ArrayList<>();
        for (DdevolModel dd : detalles) {
            EjemplaresModel e = dd.getEjemplar();
            if (e.getDisponible() != 1) {
                return error(HttpStatus.CONFLICT,
                        "No se puede anular: el ejemplar " + e.getCodinv() + " fue prestado nuevamente.");
            }
            DprestamoModelPk pk = new DprestamoModelPk();
            pk.setCodp(m.getMprestamo().getCodp());
            pk.setCodinv(e.getCodinv());
            detalleRepo.findById(pk).ifPresent(prestamos::add);
        }

        // Revierte devueltos -> prestados
        for (DprestamoModel dp : prestamos) {
            dp.setEstado(1);
            detalleRepo.save(dp);
            EjemplaresModel e = dp.getEjemplar();
            e.setDisponible(0);
            ejemplaresRepo.save(e);
        }
        ddevolRepo.deleteAll(detalles);
        ddevolRepo.flush();            // DDEVOL se borra antes que MDEVOL
        mdevolRepo.delete(m);
        return ResponseEntity.ok("Devolución anulada correctamente.");
    }

    private ResponseEntity<String> error(HttpStatus s, String msg) {
        return ResponseEntity.status(s).body(msg);
    }
}