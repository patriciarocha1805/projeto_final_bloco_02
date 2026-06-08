package com.generation.projeto_final_bloco_02.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity 
@Table(name = "tb_categorias")

public class Categoria {

	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "O Tipo é obrigatório!")
	private String tipoCategoria;
	
	@NotBlank(message = "A Descrição do medicamento é  obrigatória!")
	private String descricaoCategoria;
	
	@NotBlank(message = "A Indicação Terapêutica é  obrigatória!")
	private String indicacaoTerapeutica;
	
	@NotBlank(message = "A posologia é obrigatória!")
	private String posologia;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTipoCategoria() {
		return tipoCategoria;
	}

	public void setTipoCategoria(String tipoCategoria) {
		this.tipoCategoria = tipoCategoria;
	}

	public String getDescricaoCategoria() {
		return descricaoCategoria;
	}

	public void setDescricaoCategoria(String descricaoCategoria) {
		this.descricaoCategoria = descricaoCategoria;
	}

	public String getIndicacaoTerapeutica() {
		return indicacaoTerapeutica;
	}

	public void setIndicacaoTerapeutica(String indicacaoTerapeutica) {
		this.indicacaoTerapeutica = indicacaoTerapeutica;
	}

	public String getPosologia() {
		return posologia;
	}

	public void setPosologia(String posologia) {
		this.posologia = posologia;
	}
	

}
