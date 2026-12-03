package br.com.Juan_J0rge.animal.service.Repositorios;

import br.com.Juan_J0rge.animal.service.entidades.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository<Animal, Integer>{
}

