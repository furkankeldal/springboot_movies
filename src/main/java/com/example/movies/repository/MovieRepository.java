package com.example.movies.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movies.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
	
	List<Movie> findByGenresContainingIgnoreCase(String genres);
	
	List<Movie> findByOriginalTitleContainingIgnoreCase(String originalTitle);

}
