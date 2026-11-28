package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ProyectoTaller1.ProyectoTaller2026.model.*;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.DetallePrestamoDTO;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.EjemplarDispDTO;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.EstudianteDTO;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.PrestamoDTO;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.PrestamoRequest;
import com.ProyectoTaller1.ProyectoTaller2026.repository.*;

@Service
public class PrestamoService {

    @Autowired private MprestamoRepo prestamoRepo;
    @Autowired private DprestamoRepo detalleRepo;
    @Autowired private EjemplaresRepo ejemplaresRepo;
    @Autowired private UsuarioRepo usuarioRepo;
    @Autowired private DatosRepo datosRepo;

    @Transactional(readOnly = true)
    public List<PrestamoDTO> listar() { return prestamoRepo.listarTodos(); }

    @Transactional(readOnly = true)
    public List<DetallePrestamoDTO> detalle(int codp) { return detalleRepo.detalle(codp); }

    @Transactional(readOnly = true)
    public List<EstudianteDTO> estudiantes() { return prestamoRepo.listarEstudiantes(); }

    @Transactional(readOnly = true)
    public List<EjemplarDispDTO> ejemplaresDisponibles() { return ejemplaresRepo.disponibles(); }

    @Transactional
    public ResponseEntity<String> addPrestamo(PrestamoRequest r) {
        if (r.fecha() == null || r.fini() == null || r.ffin() == null) {
            return error(HttpStatus.BAD_REQUEST, "Las fechas son obligatorias.");
        }
        if (r.ffin().isBefore(r.fini())) {
            return error(HttpStatus.BAD_REQUEST, "La fecha fin no puede ser anterior a la fecha inicio.");
        }
        if (r.tipopres() != 1 && r.tipopres() != 2) {
            return error(HttpStatus.BAD_REQUEST, "Tipo de préstamo inválido.");
        }
        if (r.codinvs() == null || r.codinvs().isEmpty()) {
            return error(HttpStatus.BAD_REQUEST, "Debe seleccionar al menos un ejemplar.");
        }
        if (new HashSet<>(r.codinvs()).size() != r.codinvs().size()) {
            return error(HttpStatus.BAD_REQUEST, "Hay ejemplares repetidos en el detalle.");
        }
        Optional<DatosModel> datos = datosRepo.findById(r.ci());
        if (datos.isEmpty()) return error(HttpStatus.NOT_FOUND, "El estudiante no existe.");
        Optional<UsuarioModel> usuario = usuarioRepo.findById(r.login());
        if (usuario.isEmpty()) return error(HttpStatus.BAD_REQUEST, "El usuario no existe.");

        // Validar TODO antes de guardar nada
        List<EjemplaresModel> ejemplares = new ArrayList<>();
        for (Integer codinv : r.codinvs()) {
            Optional<EjemplaresModel> opt = ejemplaresRepo.findById(codinv);
            if (opt.isEmpty()) return error(HttpStatus.NOT_FOUND, "El ejemplar " + codinv + " no existe.");
            EjemplaresModel e = opt.get();
            if (e.getEstado() != 1) {
                return error(HttpStatus.CONFLICT, "El ejemplar " + codinv + " está dado de baja.");
            }
            if (e.getDisponible() != 1) {
                return error(HttpStatus.CONFLICT, "El ejemplar " + codinv + " ya está prestado.");
            }
            ejemplares.add(e);
        }

        MprestamoModel m = new MprestamoModel();
        m.setCodp(prestamoRepo.siguienteCodp());
        m.setFecha(r.fecha());
        m.setFini(r.fini());
        m.setFfin(r.ffin());
        m.setTipopres(r.tipopres());
        m.setEstado(1);
        m.setDatos(datos.get());
        m.setUsuario(usuario.get());
        prestamoRepo.save(m);

        for (EjemplaresModel e : ejemplares) {
            DprestamoModelPk pk = new DprestamoModelPk();
            pk.setCodp(m.getCodp());
            pk.setCodinv(e.getCodinv());

            DprestamoModel d = new DprestamoModel();
            d.setId(pk);
            d.setMprestamo(m);
            d.setEjemplar(e);
            d.setEstado(1); // prestado
            detalleRepo.save(d);

            e.setDisponible(0);
            ejemplaresRepo.save(e);
        }
        return ResponseEntity.ok("Préstamo registrado correctamente.");
    }

    @Transactional
    public ResponseEntity<String> eliminar(int codp) {
        Optional<MprestamoModel> opt = prestamoRepo.findById(codp);
        if (opt.isEmpty()) return error(HttpStatus.NOT_FOUND, "El préstamo no existe.");
        MprestamoModel m = opt.get();

        if (!m.getDevoluciones().isEmpty()) {
            return error(HttpStatus.CONFLICT, "No se puede eliminar: el préstamo tiene devoluciones registradas.");
        }

        // Libera los ejemplares que seguían prestados
        for (DprestamoModel d : m.getDetallesPrestamo()) {
            if (d.getEstado() == 1) {
                EjemplaresModel e = d.getEjemplar();
                e.setDisponible(1);
                ejemplaresRepo.save(e);
            }
        }
        detalleRepo.deleteAll(m.getDetallesPrestamo());
        detalleRepo.flush();          // el detalle se borra antes que la cabecera
        prestamoRepo.delete(m);
        return ResponseEntity.ok("Préstamo eliminado correctamente.");
    }
    @Transactional(readOnly = true)
    public List<PrestamoDTO> listarPorCodper(Integer ci) {
        return prestamoRepo.listarPorCodper(ci);
    }
    private ResponseEntity<String> error(HttpStatus s, String msg) {
        return ResponseEntity.status(s).body(msg);
    }
}