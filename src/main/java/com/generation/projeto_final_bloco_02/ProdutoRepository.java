package com.generation.projeto_final_bloco_02;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.projeto_final_bloco_02.model.Produto;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
	
	 List<Produto> findByNomeProdutoContainingIgnoreCase(String nomeProduto);

}
