package com.PruebasTYT.app.Repository;

import com.PruebasTYT.app.Entity.Coordinador;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CoordinadorRepository extends MongoRepository<Coordinador, String> {
	Coordinador findByUsuario(String usuario);
}