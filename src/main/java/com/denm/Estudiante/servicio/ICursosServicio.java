package com.denm.Estudiante.servicio;

import java.util.List;

import com.denm.Estudiante.modelo.entidad.Cursos;



public interface ICursosServicio {
	
	public Cursos insertarCursos(Cursos cursos);
	public Cursos editarCursos(int idCursos);
	public void eliminarCursos(int idCursos);
	public List<Cursos> listarCursos();

}
