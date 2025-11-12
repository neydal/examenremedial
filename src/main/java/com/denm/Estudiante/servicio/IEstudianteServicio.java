package com.denm.Estudiante.servicio;

import java.util.List;

import com.denm.Estudiante.modelo.entidad.Estudiante;

public interface IEstudianteServicio {
	
	public Estudiante insertarEstudiante(Estudiante estudiante);
	public Estudiante editarEstudiante(int idEstudiante);
	public void eliminarEstudiante(int idEstudiante);
	public List<Estudiante> listarEstudiante();

}
