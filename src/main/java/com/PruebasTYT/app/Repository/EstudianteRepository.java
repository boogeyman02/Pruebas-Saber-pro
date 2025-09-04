package com.PruebasTYT.app.Repository;

import com.PruebasTYT.app.Entity.Estudiante;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EstudianteRepository extends MongoRepository<Estudiante, String> {
	Estudiante findByUsuario(String usuario);
}