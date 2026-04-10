package com.app.movies.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.movies.dto.MovieResponseDTO;
import com.app.movies.services.MovieServiceLMPL;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/movies")
public class MovieController {
  
  @Autowired
  private MovieServiceLMPL service;

  @GetMapping
  public ResponseEntity<List<MovieResponseDTO>> getAllMovies(){
    List<MovieResponseDTO> movies = service.getAllMovies();
    
    return ResponseEntity.ok(movies); 
  };
  
  @GetMapping("/{id}")
  public ResponseEntity<?> getMovieById(@PathVariable Long id){
    Optional<MovieResponseDTO> movie = service.getMovieById(id);

    if(movie.isEmpty()){
      return ResponseEntity.status(404).body("Movie not found");
    }

    return ResponseEntity.ok(movie);
  };
};
