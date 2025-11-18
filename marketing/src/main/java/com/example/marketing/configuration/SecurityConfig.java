package com.example.marketing.configuration;


import com.example.marketing.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

	private final UserRepository userRepository;

	@Bean
	public UserDetailsService userDetailsService() {
		return email -> userRepository.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("User not found: " + email));
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService());
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

	// ⭐⭐⭐ AGREGAR ESTO - Forzar que GraphiQL NO sea ignorado
	@Bean
	public WebSecurityCustomizer webSecurityCustomizer() {
		return (web) -> web.ignoring()
				// Solo ignora recursos estáticos reales (CSS, JS, imágenes)
				.requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**")
				// NO ignores /graphiql ni /graphql
				;
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		System.out.println("🔒 SecurityFilterChain inicializado");

		http
				.csrf(csrf -> csrf.disable())

				.authorizeHttpRequests(auth -> auth
						// ⭐ PROTEGER GraphiQL PRIMERO
						.requestMatchers("/graphiql/**").authenticated()
						.requestMatchers("/graphiql").authenticated()
						.requestMatchers("/graphql").authenticated()

						// ENDPOINTS PÚBLICOS
						.requestMatchers(
								"/api/v1/users/register",
								"/api/v1/users/login",
								"/swagger-ui/**",
								"/v3/api-docs/**"
						).permitAll()

						// AUTORIZACIONES
						.requestMatchers("/api/v1/authors/**")
						.hasAnyRole("ADMIN", "USER")

						.requestMatchers("/api/v1/users/**")
						.hasRole("ADMIN")

						// TODO LO DEMÁS REQUIERE LOGIN
						.anyRequest().authenticated()
				)

				.formLogin(form -> form
						.defaultSuccessUrl("/graphiql", true)
						.permitAll()
				)

				.httpBasic(withDefaults())

				.authenticationProvider(authenticationProvider())

				.sessionManagement(sess ->
						sess.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
				)

				.logout(logout -> logout
						.logoutUrl("/signout")
						.permitAll()
				);

		return http.build();
	}
}