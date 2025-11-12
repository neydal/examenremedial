package com.denm.Estudiante.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.denm.Estudiante.modelo.entidad.Cursos;
import com.denm.Estudiante.repositorio.ICursosRepositorio;
import com.denm.Estudiante.servicio.ICursosServicio;

@Service
@Component
public class CursosServicioImpl implements ICursosServicio{
	
	@Autowired
	private ICursosRepositorio repositorio;

	@Override
	public Cursos insertarCursos(Cursos cursos) {
		// TODO Auto-generated method stub
		return repositorio.save(cursos);
	}

	@Override
	public Cursos editarCursos(int idCursos) {
		// TODO Auto-generated method stub
		return repositorio.findById(idCursos).get();
	}

	@Override
	public void eliminarCursos(int idCursos) {
		// TODO Auto-generated method stub
		repositorio.delete(editarCursos(idCursos));
	}

	@Override
	public List<Cursos> listarCursos() {
		// TODO Auto-generated method stub
		return repositorio.findAll();
	}

}
