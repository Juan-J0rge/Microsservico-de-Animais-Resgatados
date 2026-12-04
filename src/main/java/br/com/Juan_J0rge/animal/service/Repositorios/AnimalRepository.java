package br.com.Juan_J0rge.animal.service.Repositorios;

import br.com.Juan_J0rge.animal.service.entidades.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Integer>{
    @Query("SELECT a FROM Animal a WHERE a.dataAdocao IS NULL ORDER BY a.dataEntrada")
    List<Animal> findNotAdopted();

    @Query("SELECT a FROM Animal a WHERE a.dataAdocao IS NOT NULL ORDER BY a.dataEntrada")
    List<Animal> findAdopted();

    @Query("SELECT a FROM Animal a WHERE LOWER(a.cachorroOuGato) = 'cachorro'")
    List<Animal> findAllDogs();

    @Query("SELECT a FROM Animal a WHERE LOWER(a.cachorroOuGato) = 'gato'")
    List<Animal> findAllCats();
}

