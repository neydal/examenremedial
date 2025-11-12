package com.denm.Estudiante.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.denm.Estudiante.modelo.entidad.Estudiante;

@Component
@Repository
public interface IEstudianteRepositorio extends JpaRepository<Estudiante, Integer>{

}
