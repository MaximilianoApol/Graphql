package com.example.marketing.controller;

import com.example.marketing.dto.AuthorResponse;
import com.example.marketing.service.AuthorService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class AuthorController {

	private final AuthorService service;


	@QueryMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public List<AuthorResponse> getAll(
			@Argument Integer page,
			@Argument Integer pageSize
	) {
		int p = (page != null) ? page : 0;
		int size = (pageSize != null) ? pageSize : 10;
		return service.getAll(p, size);
	}

	@QueryMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public AuthorResponse findById(@Argument Integer authorApiId) {
		return service.findById(authorApiId);
	}

	@QueryMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public List<AuthorResponse> searchByUsername(@Argument String search) {
		return service.searchByUsername(search);
	}

	@QueryMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public List<AuthorResponse> getAllOrderByFollowers(
			@Argument Integer page,
			@Argument Integer pageSize
	) {
		int p = (page != null) ? page : 0;
		int size = (pageSize != null) ? pageSize : 10;
		return service.getAllOrderByFollowers(p, size);
	}

	@QueryMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public List<AuthorResponse> findByFollowerCountRange(
			@Argument Integer min,
			@Argument Integer max,
			@Argument Integer page,
			@Argument Integer pageSize
	) {
		int p = (page != null) ? page : 0;
		int size = (pageSize != null) ? pageSize : 10;
		return service.findByFollowerCountRange(min, max, p, size);
	}
}
