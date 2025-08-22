package com.example.movies.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.movies.entity.Movie;
import com.example.movies.service.MovieService;

@RestController
@RequestMapping("/Movies")
public class MovieController {
	
	@Autowired
	private MovieService movieService;
	
	
	@GetMapping
	public List<Movie> getAllMovies(){
		return movieService.getAllMovies();
	}
	
	@PostMapping
	public Movie addMovie(@RequestBody Movie movie) {
		return movieService.addMovie(movie);
	}
	
	@DeleteMapping("/{id}")
	public void deleteMovie(@PathVariable Long id) {
		movieService.deleteMovieById(id);
	}
	
	@GetMapping("/search/genres")
	public List<Movie> getMoviesByGenres(@RequestParam String genres){
		return movieService.getMoviesByGenres(genres);
	}
	
	@GetMapping("/search/title")
	public List<Movie> getMoviesByOriginalTitle(@RequestParam String originalTitle){
		return movieService.getMoviesByOriginalTitle(originalTitle);
	}
	
	
	
	
	
	
	
	
	
	

}
