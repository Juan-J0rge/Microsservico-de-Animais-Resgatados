package br.com.Juan_J0rge.animal.service.controllers;

import br.com.Juan_J0rge.animal.service.Repositorios.AnimalRepository;
import br.com.Juan_J0rge.animal.service.entidades.Animal;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/animais")
public class AnimalController {

    private AnimalRepository repository;

    public  AnimalController(AnimalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    private List<Animal> findAll() {
        return repository.findAll();
    }

    @PostMapping
    private Animal create(@RequestBody Animal animal) {
        return repository.save(animal);
    }

    @GetMapping("/not-adopted")
    private List<Animal> findNotAdopted() {
        return  repository.findNotAdopted();
    }

    @GetMapping("/adopted")
    private List<Animal> findAdopted() {
        return  repository.findAdopted();
    }

    @GetMapping("/all-dogs")
    private List<Animal> findAllDogs() {return  repository.findAllDogs();}

    @GetMapping("/all-cats")
    private List<Animal> findAllCats() {return  repository.findAllCats();}

}
