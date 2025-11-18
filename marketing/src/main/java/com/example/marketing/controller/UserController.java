package com.example.marketing.controller;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.marketing.dto.UserRequest;
import com.example.marketing.dto.UserResponse;
import com.example.marketing.service.UserService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService service;
	private final PasswordEncoder passwordEncoder;

	// Registro público (solo crea ROLE_USER)
	@PostMapping("/register")
	public UserResponse register(@RequestBody UserRequest user) {
		user.setRole("ROLE_USER"); // Cada usuario nuevo será USER
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return service.create(user);
	}

	// Crear usuario con cualquier rol (solo para ADMIN)
	@PostMapping("/create")
	@PreAuthorize("hasRole('ADMIN')")
	public UserResponse createByAdmin(@RequestBody UserRequest user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return service.create(user);
	}
}
