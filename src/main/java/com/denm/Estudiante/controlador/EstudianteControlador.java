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

import com.denm.Estudiante.modelo.entidad.Estudiante;
import com.denm.Estudiante.servicio.ICursosServicio;
import com.denm.Estudiante.servicio.IEstudianteServicio;
import com.denm.Estudiante.modelo.entidad.Cursos;


@RestController
@RequestMapping("api/Estudiante")
public class EstudianteControlador {
	
	@Autowired
	private IEstudianteServicio servicio;
	
	@Autowired
	private ICursosServicio servicioCursos;
	
	@GetMapping
	public List<Estudiante> listarEstudiante(){
		return servicio.listarEstudiante();
	}
	
	@PostMapping
	public Estudiante insertarEstudiante(@RequestBody Estudiante estudiante) {
		if(estudiante.getFkIdCursos() !=null && estudiante.getFkIdCursos().getIdCursos() > 0) {
			Cursos cursos = servicioCursos.editarCursos(
					      estudiante.getFkIdCursos().getIdCursos());
			if(cursos != null) {
				estudiante.setFkIdCursos(cursos);
			}else {
				throw new RuntimeException(
						"El curso  con Id:"+estudiante.getFkIdCursos().getIdCursos()+
						" no existe");
			}
		}else {
			throw new RuntimeException("El rol es obligatorio");
		}
		return servicio.insertarEstudiante(estudiante);
	}
	
	@GetMapping("/{id}")
	public Estudiante editarEstudiante(@PathVariable int id) {
		return servicio.editarEstudiante(id);
	}
	
	@DeleteMapping("/{id}")
	public void eliminarEstudiante(@PathVariable int id) {
		servicio.eliminarEstudiante(id);
	}
	

}
