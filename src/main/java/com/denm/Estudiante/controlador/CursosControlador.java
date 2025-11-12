package com.denm.Estudiante.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.denm.Estudiante.modelo.entidad.Cursos;
import com.denm.Estudiante.servicio.ICursosServicio;

@RestController
@RequestMapping("api/Cursos")
public class CursosControlador {
	
	@Autowired
	private ICursosServicio servicio;
	
	@GetMapping
	public List<Cursos> listarCursos(){
		return servicio.listarCursos();
	}
	
	@PostMapping
	public Cursos insertarCursos(@RequestBody Cursos Cursos) {
		return servicio.insertarCursos(Cursos);
	}
	
	@GetMapping("/{id}")
	public Cursos editarCursos(@PathVariable int id) {
		return servicio.editarCursos(id);
	}
	
	@DeleteMapping("/{id}")
	public void eliminarCursos(@PathVariable int id) {
		servicio.eliminarCursos(id);
	}

}
