package br.com.senac.animais.repositorio;

import br.com.senac.animais.entidades.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository <Animal, long>{
}
