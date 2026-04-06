package br.com.senac.animais.controller;

import br.com.senac.animais.dto.AnimalRequestDTO;
import br.com.senac.animais.entidades.Animal;
import br.com.senac.animais.repositorio.AnimalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/animais")
@CrossOrigin

public class AnimalController {

    private AnimalRepository animalRepository;

    public AnimalController (AnimalRepository animalRepository){
        this.animalRepository = animalRepository;
    }
    @GetMapping("/listar")
    public ResponseEntity<List<Animal>> listar(){
        List<Animal> animalList = animalRepository.findAll();

        if (animalList.isEmpty()){
            return ResponseEntity.status(204).body(null);
        }

        return ResponseEntity.ok(animalList);
    }

    @PostMapping("/criar")
    public ResponseEntity<Animal> criar (@RequestBody AnimalRequestDTO cliente){
        Animal animalPersist = new Animal();
        animalPersist.setNome(cliente.getNome());
        animalPersist.setIdade(cliente.getIdade());

        Animal retorno = animalRepository.save(animalPersist);

        return ResponseEntity.status(201).body(retorno);
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Animal> atualizar(@RequestBody AnimalRequestDTO cliente, @PathVariable Long id){

        if (animalRepository.existsById(id)){
            Animal animalPersist = new Animal();
            animalPersist.setNome(cliente.getNome());
            animalPersist.setIdade(cliente.getIdade());
            animalPersist.setId(id);

            Animal retorno = animalRepository.save(animalPersist);

            return ResponseEntity.ok(retorno);
        }

        return ResponseEntity.badRequest().body(null);

    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){

        if (animalRepository.existsById(id)){
            animalRepository.deleteById(id);
            return ResponseEntity.ok(null);
        }

        return ResponseEntity.badRequest().body(null);
    }
}
