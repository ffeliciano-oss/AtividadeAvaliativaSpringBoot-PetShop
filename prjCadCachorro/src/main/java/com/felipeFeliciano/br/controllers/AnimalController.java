package com.felipeFeliciano.br.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.felipeFeliciano.br.entities.Animal;
import com.felipeFeliciano.br.services.AnimalService;

@RestController
@RequestMapping("/animais")
public class AnimalController {

	private AnimalService animalservice;
	
	public AnimalController(AnimalService animalservice) {
		this.animalservice=animalservice;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Animal> getAnimal(@PathVariable Long id){
		Animal animal = animalservice.getAnimalPorId(id);
		if(animal != null) {
			return ResponseEntity.ok(animal);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping
	public List<Animal> getAnimais(){
		return animalservice.getTodosAnimais();
	}
	
	@PostMapping("/create")
	public Animal salvarAnimal (
			@RequestParam("nome") String nome,
			@RequestParam("tipo") String tipo,
			@RequestParam("raca") String raca,
			@RequestParam("idade") int idade,
			@RequestParam("sexo") char sexo,
			@RequestParam("tutor") String tutor,
			@RequestParam("foto") MultipartFile foto) throws IOException {
		byte[] imageBytes = foto.getBytes();
		Animal animal = new Animal();
		animal.setNome(nome);
		animal.setTipo(tipo);
		animal.setRaca(raca);
		animal.setIdade(idade);
		animal.setSexo(sexo);
		animal.setTutor(tutor);
		animal.setFoto(imageBytes);
		
		return animalservice.salvarAnimal(animal);
	}
	
	@DeleteMapping("{id}")
	public void removerAnimal(@PathVariable Long id) {
		animalservice.removerAnimal(id);
	}
}
