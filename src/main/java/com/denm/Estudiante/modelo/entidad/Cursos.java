package com.denm.Estudiante.modelo.entidad;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
public class Cursos implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idCursos;
	private String nombreCursos;
	private String estadoCursos;
	
	@ToString.Exclude
	@OneToMany(mappedBy = "fkIdEstudiante", cascade = CascadeType.REFRESH)
	@JsonBackReference
	private List<Estudiante> listaEstudiante = new ArrayList<>();

}
