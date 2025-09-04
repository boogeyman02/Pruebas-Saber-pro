package com.PruebasTYT.app.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

	@GetMapping("/")
	public String index() {
		return "index"; // Retorna index.html
	}

	@GetMapping("/barney")
	public String barney() {
		return "barney";
	}
	@GetMapping("/Requisitos")
	public String requisitos() {
		return "requisitos"; 
	}
	@GetMapping("/Historias")
	public String historias() {
		return "historias"; 
	}
	
}
