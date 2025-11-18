package com.example.marketing.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AuthorRequest(
		@NotBlank(message = "El nombre de usuario es obligatorio")
		@Size(min = 2, max = 50)
		String username,

		@NotNull(message = "El campo de verificación es obligatorio")
		Boolean verified,

		@Min(value = 0, message = "El número de seguidores no puede ser negativo")
		Integer follower,

		@NotNull(message = "El campo de influencer prioritario es obligatorio")
		Boolean priority
) {}
