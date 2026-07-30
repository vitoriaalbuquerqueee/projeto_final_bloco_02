package com.generation.farmacia.repository;

import com.generation.farmacia.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoriaRepository extends JpaRepository <Categoria, Long> {
	
	// Método para buscar categoria por nome
	public java.util.List<Categoria> findAllByNomeContainingIgnoreCase(String nome);

}