package com.felipeFeliciano.br.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.felipeFeliciano.br.entities.Animal;
import com.felipeFeliciano.br.repositories.AnimalRepository;

@Service
public class AnimalService {
	
	private AnimalRepository animalrepository;
	
	public AnimalService(AnimalRepository animalrepository) {
		this.animalrepository=animalrepository;
	}
	
	public Animal getAnimalPorId(Long id) {
		return animalrepository.findById(id).orElse(null);
	}
	
	public List<Animal> getTodosAnimais(){
		return animalrepository.findAll();
	}
	
	public Animal salvarAnimal(Animal animal) {
		return animalrepository.save(animal);
	}
	
	public void removerAnimal(Long id) {
		animalrepository.deleteById(id);
	}
}
