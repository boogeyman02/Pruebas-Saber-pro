package com.PruebasTYT.app.Repository;

import com.PruebasTYT.app.Entity.Estudiante;
import com.PruebasTYT.app.Entity.Resultado;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ResultadoRepository extends MongoRepository<Resultado, String> {

	List<Resultado> findByEstudiante(Estudiante estudiante);

	List<Resultado> findByEstudianteId(String estudianteId);

	List<Resultado> findTop10ByOrderByPuntajeTotalDesc();

	List<Resultado> findAllByOrderByPuntajeTotalDesc();
}