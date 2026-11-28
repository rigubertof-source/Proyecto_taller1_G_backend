package com.ProyectoTaller1.ProyectoTaller2026.model;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "editoriales")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class EditorialesModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int code;
    private String nombre;
    private int estado;
    
    @OneToMany(mappedBy = "editorial", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<TextosModel> textos;
}
