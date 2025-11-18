package com.example.marketing.repository;

import com.example.marketing.model.Author;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Integer> {

	List<Author> findByUsernameContainingIgnoreCase(String username);

	List<Author> findAllByOrderByFollowerCountDesc( Pageable pageable);

	List<Author> findByFollowerCountBetween(Integer min, Integer max, Pageable pageable);
}
