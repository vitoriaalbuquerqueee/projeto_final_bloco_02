package com.generation.farmacia.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.farmacia.model.Produto;


public interface ProdutoRepository extends JpaRepository <Produto, Long> {
	
	// Método para buscar produtos por nome
	public java.util.List<Produto> findAllByNomeContainingIgnoreCase(String nome);

}
