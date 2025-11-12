package com.denm.Estudiante.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.denm.Estudiante.modelo.entidad.Estudiante;
import com.denm.Estudiante.repositorio.IEstudianteRepositorio;
import com.denm.Estudiante.servicio.IEstudianteServicio;

@Service
@Component
public class EstudianteServicioImpl implements IEstudianteServicio{
	
	@Autowired
	private IEstudianteRepositorio repositorio;

	@Override
	public Estudiante insertarEstudiante(Estudiante estudiante) {
		// TODO Auto-generated method stub
		return repositorio.save(estudiante);
	}

	@Override
	public Estudiante editarEstudiante(int idEstudiante) {
		// TODO Auto-generated method stub
		return repositorio.findById(idEstudiante).get();
	}

	@Override
	public void eliminarEstudiante(int idEstudiante) {
		// TODO Auto-generated method stub
		repositorio.delete(editarEstudiante(idEstudiante));
	}

	@Override
	public List<Estudiante> listarEstudiante() {
		// TODO Auto-generated method stub
		return repositorio.findAll();
	}

	
}
