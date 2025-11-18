package com.example.marketing.service;

import com.example.marketing.dto.AuthorResponse;
import com.example.marketing.mapper.AuthorMapper;
import com.example.marketing.model.Author;
import com.example.marketing.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

	private final AuthorRepository authorRepository;

	@Override
	public List<AuthorResponse> getAll(int page, int pageSize) {
		Pageable pageable = PageRequest.of(page, pageSize);
		return authorRepository.findAll(pageable)
				.stream()
				.map(AuthorMapper::toResponse)
				.toList();
	}

	@Override
	public AuthorResponse findById(Integer authorApiId) {
		Author author = authorRepository.findById(authorApiId)
				.orElseThrow(() -> new NoSuchElementException("Author not found with id: " + authorApiId));

		return AuthorMapper.toResponse(author);
	}

	@Override
	public List<AuthorResponse> searchByUsername(String search) {
		return authorRepository
				.findByUsernameContainingIgnoreCase(search)
				.stream()
				.map(AuthorMapper::toResponse)
				.toList();
	}

	@Override
	public List<AuthorResponse> getAllOrderByFollowers(int page, int pageSize) {

		Pageable pageable = PageRequest.of(0, 10);

		return authorRepository
				.findAllByOrderByFollowerCountDesc(pageable)
				.stream()
				.map(AuthorMapper::toResponse)
				.toList();
	}

	@Override
	public List<AuthorResponse> findByFollowerCountRange(Integer min, Integer max, int page, int pageSize) {
		Pageable pageable = PageRequest.of(0, 10);
		return authorRepository
				.findByFollowerCountBetween(min, max, pageable)
				.stream()
				.map(AuthorMapper::toResponse)
				.toList();
	}
}
