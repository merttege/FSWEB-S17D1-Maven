package com.workintech.fswebs17d1.controller;

import com.workintech.fswebs17d1.entity.Animal;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class AnimalController {
    private Map<Integer, Animal> animals;

    @GetMapping("/workintech/animal")
    public List<Animal> getAllAnimals(){
        return new ArrayList<>(animals.values());
    }

    @GetMapping("/workintech/animal/{id}")
        public Animal getAnimalById(@PathVariable Integer id){
        return animals.get(id);
    }

    @PostMapping("/workintech/animal")
    public void addAnimal(@RequestParam Integer id, @RequestParam String name){
        Animal animal = new Animal(id, name);
        animal.setId(id);
        animal.setName(name);
    }

    @PutMapping("/workintech/animal/{id}")
    public void updateAnimal(@PathVariable Integer id, @RequestBody Animal animal){
        animals.put(id, animal);
    }

    @DeleteMapping("/workintech/animal/{id}")
    public void deleteAnimal(@PathVariable Integer id){
        animals.remove(id);
    }
}
