package com.example.movies.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.movies.entity.Movie;
import com.example.movies.repository.MovieRepository;

@Service
public class MovieService {
	
	@Autowired
	private MovieRepository movieRepository;
	
	
	public List<Movie> getAllMovies(){
		return movieRepository.findAll();
	}
	public Optional<Movie> getByMoviesId(Long id){
		return movieRepository.findById(id);
	}
	
	public Movie addMovie( Movie movie) {
		return movieRepository.save(movie);
	}
	
	public void deleteMovieById(Long id) {
		movieRepository.deleteById(id);
	}
	
	public List<Movie> getMoviesByGenres(String genres){
		return movieRepository.findByGenresContainingIgnoreCase(genres);
	}
	
	public List<Movie> getMoviesByOriginalTitle(String originalTitle){
		return movieRepository.findByOriginalTitleContainingIgnoreCase(originalTitle);
	}

}
