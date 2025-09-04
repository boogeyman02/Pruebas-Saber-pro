package com.PruebasTYT.app.Entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Resultado")
public class Resultado {
	@Id
	private String id;

	@DBRef
	private Estudiante estudiante;

	private Integer puntajeTotal;
	private String nivelPuntaje;
	private Integer comunicacionEscritaPuntaje;
	private String comunicacionEscritaLevel;
	private Integer razonamientoPuntaje;
	private String razonamientoLevel;
	private Integer lecturaCriticaPuntaje;
	private String lecturaCriticaLevel;
	private Integer competenciasPuntaje;
	private String competenciasLevel;
	private Integer inglesPuntaje;
	private String inglesLevel;
	private Integer formularioProyectosIngenieriaPuntaje;
	private String formularioProyectosIngenieriaLevel;
	private Integer pensamientoCientificoPuntaje;
	private String pensamientoCientificoLevel;
	private Integer diseñoSoftwarePuntaje;
	private String diseñoSoftwareLevel;
	private String inglesGeneralLevel;
	private String nivelingles;

	private String calcularNivel(Integer puntaje) {
		if (puntaje == null || puntaje < 0 || puntaje > 300) {
			return "Error";
		} else if (puntaje >= 191 && puntaje <= 300) {
			return "Nivel 4";
		} else if (puntaje >= 156 && puntaje <= 190) {
			return "Nivel 3";
		} else if (puntaje >= 126 && puntaje <= 155) {
			return "Nivel 2";
		} else {
			return "Nivel 1";
		}
	}

	private String calcularNivelIngles(Integer puntaje) {
		if (puntaje == null || puntaje < 0 || puntaje > 300) {
			return "Error";
		} else if (puntaje > 200) {
			return "B1";
		} else if (puntaje >= 100 && puntaje <= 200) {
			return "A2";
		} else {
			return "A1";
		}
	}

	// Getters y Setters
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Estudiante getEstudiante() {
		return estudiante;
	}

	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}

	public Integer getPuntajeTotal() {
		return puntajeTotal;
	}

	public void setPuntajeTotal(Integer puntajeTotal) {
		this.puntajeTotal = puntajeTotal;
		this.nivelPuntaje = calcularNivel(puntajeTotal);
	}

	public String getNivelPuntaje() {
		return nivelPuntaje;
	}

	public void setNivelPuntaje(String nivelPuntaje) {
		this.nivelPuntaje = nivelPuntaje;
	}

	public Integer getComunicacionEscritaPuntaje() {
		return comunicacionEscritaPuntaje;
	}

	public void setComunicacionEscritaPuntaje(Integer comunicacionEscritaPuntaje) {
		this.comunicacionEscritaPuntaje = comunicacionEscritaPuntaje;
		this.comunicacionEscritaLevel = calcularNivel(comunicacionEscritaPuntaje);
	}

	public String getComunicacionEscritaLevel() {
		return comunicacionEscritaLevel;
	}

	public void setComunicacionEscritaLevel(String comunicacionEscritaLevel) {
		this.comunicacionEscritaLevel = comunicacionEscritaLevel;
	}

	public Integer getRazonamientoPuntaje() {
		return razonamientoPuntaje;
	}

	public void setRazonamientoPuntaje(Integer razonamientoPuntaje) {
		this.razonamientoPuntaje = razonamientoPuntaje;
		this.razonamientoLevel = calcularNivel(razonamientoPuntaje);
	}

	public String getRazonamientoLevel() {
		return razonamientoLevel;
	}

	public void setRazonamientoLevel(String razonamientoLevel) {
		this.razonamientoLevel = razonamientoLevel;
	}

	public Integer getLecturaCriticaPuntaje() {
		return lecturaCriticaPuntaje;
	}

	public void setLecturaCriticaPuntaje(Integer lecturaCriticaPuntaje) {
		this.lecturaCriticaPuntaje = lecturaCriticaPuntaje;
		this.lecturaCriticaLevel = calcularNivel(lecturaCriticaPuntaje);
	}

	public String getLecturaCriticaLevel() {
		return lecturaCriticaLevel;
	}

	public void setLecturaCriticaLevel(String lecturaCriticaLevel) {
		this.lecturaCriticaLevel = lecturaCriticaLevel;
	}

	public Integer getCompetenciasPuntaje() {
		return competenciasPuntaje;
	}

	public void setCompetenciasPuntaje(Integer competenciasPuntaje) {
		this.competenciasPuntaje = competenciasPuntaje;
		this.competenciasLevel = calcularNivel(competenciasPuntaje);
	}

	public String getCompetenciasLevel() {
		return competenciasLevel;
	}

	public void setCompetenciasLevel(String competenciasLevel) {
		this.competenciasLevel = competenciasLevel;
	}

	public Integer getInglesPuntaje() {
		return inglesPuntaje;
	}

	public void setInglesPuntaje(Integer inglesPuntaje) {
		this.inglesPuntaje = inglesPuntaje;
		this.inglesLevel = calcularNivel(inglesPuntaje);
		this.nivelingles = calcularNivelIngles(inglesPuntaje);
	}

	public String getInglesLevel() {
		return inglesLevel;
	}

	public void setInglesLevel(String inglesLevel) {
		this.inglesLevel = inglesLevel;
	}

	public Integer getFormularioProyectosIngenieriaPuntaje() {
		return formularioProyectosIngenieriaPuntaje;
	}

	public void setFormularioProyectosIngenieriaPuntaje(Integer formularioProyectosIngenieriaPuntaje) {
		this.formularioProyectosIngenieriaPuntaje = formularioProyectosIngenieriaPuntaje;
		this.formularioProyectosIngenieriaLevel = calcularNivel(formularioProyectosIngenieriaPuntaje);
	}

	public String getFormularioProyectosIngenieriaLevel() {
		return formularioProyectosIngenieriaLevel;
	}

	public void setFormularioProyectosIngenieriaLevel(String formularioProyectosIngenieriaLevel) {
		this.formularioProyectosIngenieriaLevel = formularioProyectosIngenieriaLevel;
	}

	public Integer getPensamientoCientificoPuntaje() {
		return pensamientoCientificoPuntaje;
	}

	public void setPensamientoCientificoPuntaje(Integer pensamientoCientificoPuntaje) {
		this.pensamientoCientificoPuntaje = pensamientoCientificoPuntaje;
		this.pensamientoCientificoLevel = calcularNivel(pensamientoCientificoPuntaje);
	}

	public String getPensamientoCientificoLevel() {
		return pensamientoCientificoLevel;
	}

	public void setPensamientoCientificoLevel(String pensamientoCientificoLevel) {
		this.pensamientoCientificoLevel = pensamientoCientificoLevel;
	}

	public Integer getDiseñoSoftwarePuntaje() {
		return diseñoSoftwarePuntaje;
	}

	public void setDiseñoSoftwarePuntaje(Integer diseñoSoftwarePuntaje) {
		this.diseñoSoftwarePuntaje = diseñoSoftwarePuntaje;
		this.diseñoSoftwareLevel = calcularNivel(diseñoSoftwarePuntaje);
	}

	public String getDiseñoSoftwareLevel() {
		return diseñoSoftwareLevel;
	}

	public void setDiseñoSoftwareLevel(String diseñoSoftwareLevel) {
		this.diseñoSoftwareLevel = diseñoSoftwareLevel;
	}

	public String getInglesGeneralLevel() {
		return inglesGeneralLevel;
	}

	public void setInglesGeneralLevel(String inglesGeneralLevel) {
		this.inglesGeneralLevel = inglesGeneralLevel;
	}

	public String getNivelingles() {
		return nivelingles;
	}

	public void setNivelingles(String nivelingles) {
		this.nivelingles = nivelingles;
	}
}