package tn.moussa.bibliotheque.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {

	@GetMapping("/v0/books")
	public String getBooksV0() {
		return "Liste des livres de la bibliothèque !";
	}

	@GetMapping("/v1/books")
	public List<String> getBooksV1() {
		return Arrays.asList("Livre 1", "Livre 2", "Livre 3");
	}
}
