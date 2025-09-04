package com.PruebasTYT.app.Controller;

import com.PruebasTYT.app.Entity.Coordinador;
import com.PruebasTYT.app.Entity.Estudiante;
import com.PruebasTYT.app.Entity.Resultado;
import com.PruebasTYT.app.Repository.CoordinadorRepository;
import com.PruebasTYT.app.Repository.EstudianteRepository;
import com.PruebasTYT.app.Repository.ResultadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/coordinador")
public class CoordinadorController {

	@Autowired
	private CoordinadorRepository coordinadorRepository;

	@Autowired
	private EstudianteRepository estudianteRepository;

	@Autowired
	private ResultadoRepository resultadoRepository;

	// Login
	@GetMapping("/login")
	public String loginForm(Model model) {
		model.addAttribute("coordinador", new Coordinador());
		return "coordinador/login";
	}

	@PostMapping("/login")
	public String login(@ModelAttribute Coordinador coordinador, Model model) {
		Coordinador existente = coordinadorRepository.findByUsuario(coordinador.getUsuario());
		if (existente != null && existente.getContraseña().equals(coordinador.getContraseña())) {
			return "redirect:/coordinador/dashboard";
		} else {
			model.addAttribute("error", "Usuario o contraseña incorrectos");
			return "coordinador/login";
		}
	}

	// Registro
	@GetMapping("/registro")
	public String registroForm(Model model) {
		model.addAttribute("coordinador", new Coordinador());
		return "coordinador/registro";
	}

	@PostMapping("/registro")
	public String registrar(@ModelAttribute Coordinador coordinador, Model model) {
		try {
			coordinadorRepository.save(coordinador);
			return "redirect:/coordinador/login";
		} catch (Exception e) {
			model.addAttribute("error", "Error al registrar el coordinador");
			return "coordinador/registro";
		}
	}

	// Dashboard
	@GetMapping("/dashboard")
	public String dashboard(Model model) {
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
		return "coordinador/dashboard";
	}

	// Calificaciones Generales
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
		return "coordinador/calificaciones_generales";
	}

	// Formulario para calificar (nuevo)
	@GetMapping("/calificar/{estudianteId}")
	public String calificarForm(@PathVariable String estudianteId, Model model) {
		Estudiante estudiante = estudianteRepository.findById(estudianteId)
				.orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
		Resultado resultado = new Resultado();
		resultado.setEstudiante(estudiante);
		model.addAttribute("resultado", resultado);
		model.addAttribute("estudiante", estudiante);
		return "coordinador/calificar";
	}

	// Formulario para editar un resultado existente
	@GetMapping("/editar_resultado/{resultadoId}")
	public String editarResultadoForm(@PathVariable String resultadoId, Model model) {
		Resultado resultado = resultadoRepository.findById(resultadoId)
				.orElseThrow(() -> new IllegalArgumentException("Resultado no encontrado"));
		Estudiante estudiante = resultado.getEstudiante();
		model.addAttribute("resultado", resultado);
		model.addAttribute("estudiante", estudiante);
		return "coordinador/calificar";
	}

	// Guardar calificación
	@PostMapping("/calificar")
	public String guardarCalificacion(@ModelAttribute Resultado resultado, Model model) {
		try {
			// Validar estudiante
			Estudiante estudiante = estudianteRepository.findById(resultado.getEstudiante().getId())
					.orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));

			// Reasignar estudiante para asegurar la relación
			resultado.setEstudiante(estudiante);

			// Forzar nuevo documento para nuevas calificaciones
			if (resultado.getId() != null && !resultadoRepository.existsById(resultado.getId())) {
				resultado.setId(null); // Limpia el ID si no corresponde a un documento existente
			}

			// Validar puntajes (0-300)
			Integer[] puntajes = { resultado.getPuntajeTotal(), resultado.getComunicacionEscritaPuntaje(),
					resultado.getRazonamientoPuntaje(), resultado.getLecturaCriticaPuntaje(),
					resultado.getCompetenciasPuntaje(), resultado.getInglesPuntaje(),
					resultado.getFormularioProyectosIngenieriaPuntaje(), resultado.getPensamientoCientificoPuntaje(),
					resultado.getDiseñoSoftwarePuntaje() };
			for (Integer puntaje : puntajes) {
				if (puntaje != null && (puntaje < 0 || puntaje > 300)) {
					model.addAttribute("error", "Los puntajes deben estar entre 0 y 300");
					model.addAttribute("estudiante", estudiante);
					return "coordinador/calificar";
				}
			}

			// Guardar el resultado
			resultadoRepository.save(resultado);
			return "redirect:/coordinador/dashboard";
		} catch (Exception e) {
			model.addAttribute("error", "Error al guardar la calificación: " + e.getMessage());
			model.addAttribute("estudiante", resultado.getEstudiante());
			return "coordinador/calificar";
		}
	}

	// Eliminar calificación
	@PostMapping("/eliminar/{resultadoId}")
	public String eliminarCalificacion(@PathVariable String resultadoId, Model model) {
		try {
			resultadoRepository.deleteById(resultadoId);
			return "redirect:/coordinador/dashboard";
		} catch (Exception e) {
			model.addAttribute("error", "Error al eliminar la calificación");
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
			return "coordinador/dashboard";
		}
	}

	// Ver notas detalladas
	@GetMapping("/ver/{estudianteId}")
	public String verNotasDetalladas(@PathVariable String estudianteId, Model model) {
		Estudiante estudiante = estudianteRepository.findById(estudianteId)
				.orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
		List<Resultado> resultados = resultadoRepository.findByEstudiante(estudiante);
		if (resultados.isEmpty()) {
			model.addAttribute("error", "El estudiante no tiene calificaciones");
			List<Estudiante> estudiantes = estudianteRepository.findAll();
			Map<String, List<Resultado>> resultadosPorEstudiante = new HashMap<>();
			for (Estudiante e : estudiantes) {
				List<Resultado> r = resultadoRepository.findByEstudiante(e);
				if (!r.isEmpty()) {
					resultadosPorEstudiante.put(e.getId(), r);
				}
			}
			model.addAttribute("estudiantes", estudiantes);
			model.addAttribute("resultadosPorEstudiante", resultadosPorEstudiante);
			return "coordinador/dashboard";
		}
		model.addAttribute("resultados", resultados);
		model.addAttribute("estudiante", estudiante);
		return "coordinador/ver_calificaciones";
	}

}