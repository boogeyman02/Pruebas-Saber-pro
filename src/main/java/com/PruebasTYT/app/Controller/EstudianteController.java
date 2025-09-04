package com.PruebasTYT.app.Controller;

import com.PruebasTYT.app.Entity.Estudiante;
import com.PruebasTYT.app.Entity.Resultado;
import com.PruebasTYT.app.Repository.EstudianteRepository;
import com.PruebasTYT.app.Repository.ResultadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/estudiante")
public class EstudianteController {

	@Autowired
	private EstudianteRepository estudianteRepository;

	@Autowired
	private ResultadoRepository resultadoRepository;

	// Mostrar formulario de login
	@GetMapping("/login")
	public String loginForm(Model model) {
		model.addAttribute("estudiante", new Estudiante());
		return "estudiante/login";
	}

	// Procesar login
	@PostMapping("/login")
	public String login(@ModelAttribute Estudiante estudiante, Model model) {
		Estudiante existente = estudianteRepository.findByUsuario(estudiante.getUsuario());
		if (existente != null && existente.getContraseña().equals(estudiante.getContraseña())) {
			return "redirect:/estudiante/dashboard/" + existente.getId();
		} else {
			model.addAttribute("error", "Usuario o contraseña incorrectos");
			return "estudiante/login";
		}
	}

	// Mostrar formulario de registro
	@GetMapping("/registro")
	public String registroForm(Model model) {
		model.addAttribute("estudiante", new Estudiante());
		return "estudiante/registro";
	}

	// Procesar registro
	@PostMapping("/registro")
	public String registrar(@ModelAttribute Estudiante estudiante, Model model) {
		try {
			estudianteRepository.save(estudiante);
			return "redirect:/estudiante/login";
		} catch (Exception e) {
			model.addAttribute("error", "Error al registrar el estudiante");
			return "estudiante/registro";
		}
	}

	// Dashboard Principal
	@GetMapping("/dashboard/{estudianteId}")
	public String dashboard(@PathVariable String estudianteId, Model model) {
		Estudiante estudiante = estudianteRepository.findById(estudianteId)
				.orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
		model.addAttribute("estudiante", estudiante);
		model.addAttribute("menu", "dashboard");
		return "estudiante/dashboard";
	}

	// Ver Resultados
	@GetMapping("/resultados/{estudianteId}")
	public String verResultados(@PathVariable String estudianteId, Model model) {
		Estudiante estudiante = estudianteRepository.findById(estudianteId)
				.orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
		List<Resultado> resultados = resultadoRepository.findByEstudianteId(estudianteId);
		model.addAttribute("estudiante", estudiante);
		model.addAttribute("resultados", resultados);
		model.addAttribute("menu", "resultados");
		return "estudiante/dashboard";
	}

	// Ver Ranking (Top 10 puntajes generales más altos)
	@GetMapping("/ranking")
	public String verRanking(Model model) {
		// Obtener todos los resultados ordenados por puntajeTotal
		List<Resultado> resultados = resultadoRepository.findAllByOrderByPuntajeTotalDesc();

		// Preparar datos para el ranking: nombre y puntaje total
		List<Object[]> rankingData = resultados.stream()
				.filter(r -> r.getEstudiante() != null && r.getPuntajeTotal() != null)
				.map(r -> new Object[] {
						r.getEstudiante().getPrimerNombre() + " " + r.getEstudiante().getPrimerApellido(),
						r.getPuntajeTotal() })
				.collect(Collectors.toList());

		model.addAttribute("rankingData", rankingData);
		model.addAttribute("menu", "ranking");
		return "estudiante/dashboard";
	}

	// Editar Datos Personales (Vista)
	@GetMapping("/editar_datos/{estudianteId}")
	public String editarDatosForm(@PathVariable String estudianteId, Model model) {
		Estudiante estudiante = estudianteRepository.findById(estudianteId)
				.orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
		model.addAttribute("estudiante", estudiante);
		model.addAttribute("menu", "editar_datos");
		return "estudiante/dashboard";
	}

	// Editar Datos Personales (Procesar Formulario)
	@PostMapping("/editar_datos/{estudianteId}")
	public String editarDatos(@PathVariable String estudianteId, @ModelAttribute Estudiante estudianteActualizado) {
		Estudiante estudiante = estudianteRepository.findById(estudianteId)
				.orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
		// Actualizar solo los campos permitidos
		estudiante.setPrimerNombre(estudianteActualizado.getPrimerNombre());
		estudiante.setPrimerApellido(estudianteActualizado.getPrimerApellido());
		estudiante.setSegundoApellido(estudianteActualizado.getSegundoApellido());
		estudiante.setTipoDocumento(estudianteActualizado.getTipoDocumento());
		estudiante.setDocumento(estudianteActualizado.getDocumento());
		estudiante.setEmail(estudianteActualizado.getEmail());
		// No actualizamos usuario ni contraseña
		estudianteRepository.save(estudiante);
		return "redirect:/estudiante/dashboard/" + estudianteId;
	}

	// Cerrar Sesión
	@GetMapping("/logout")
	public String logout() {
		return "redirect:/estudiante/login";
	}

	@GetMapping("/calificaciones_generales")
	public String calificacionesGenerales(Model model) {
		List<Estudiante> estudiantes = estudianteRepository.findAll();
		Map<String, List<Resultado>> resultadosPorEstudiante = new HashMap<>();
		for (Estudiante estudiante : estudiantes) {
			List<Resultado> resultados = resultadoRepository.findByEstudiante(estudiante);
			if (!resultados.isEmpty()) {
				resultadosPorEstudiante.put(estudiante.getId(), resultados);
			}
		}
		model.addAttribute("estudiantes", estudiantes);
		model.addAttribute("resultadosPorEstudiante", resultadosPorEstudiante);
		return "estudiante/calificaciones_generales";
	}

}