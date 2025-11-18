package com.example.marketing.service;

import java.util.List;

import com.example.marketing.dto.AuthorResponse;

public interface AuthorService {


	// Lista paginada de autores
	List<AuthorResponse> getAll(int page, int pageSize);

	// Buscar por ID
	AuthorResponse findById(Integer authorApiId);

	// Buscar por username (búsqueda parcial)
	List<AuthorResponse> searchByUsername(String search);

	// Listar ordenados por followers (descendente, por ejemplo)
	List<AuthorResponse> getAllOrderByFollowers(int page, int pageSize);

	// Buscar por rango de followers con paginación
	List<AuthorResponse> findByFollowerCountRange(Integer min, Integer max, int page, int pageSize);
}
