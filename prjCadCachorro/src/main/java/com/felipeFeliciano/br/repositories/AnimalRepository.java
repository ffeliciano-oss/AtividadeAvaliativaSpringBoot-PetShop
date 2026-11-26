package com.felipeFeliciano.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.felipeFeliciano.br.entities.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long>{

}
