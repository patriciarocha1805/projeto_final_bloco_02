package com.generation.projeto_final_bloco_02.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.projeto_final_bloco_02.model.Categoria;
import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
	List<Categoria> findByNomeContainingIgnoreCase(String nome);

}
