package com.app.movies.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.movies.dto.MovieResponseDTO;
import com.app.movies.mappers.MovieMapper;
import com.app.movies.models.Movie;
import com.app.movies.repository.MovieRepository;

@Service
public class MovieServiceLMPL implements MovieService {
  
  @Autowired
  private MovieRepository movieRepository;

  public List<MovieResponseDTO> getAllMovies(){
    List<MovieResponseDTO> movies = movieRepository.findAll()
      .stream()
      .map(MovieMapper::toDTO)
      .toList();

    return movies;
  };

  public Optional<MovieResponseDTO> getMovieById(Long id){
    Optional<Movie> movie = movieRepository.findById(id);
    Optional<MovieResponseDTO> movieDto = movie.map(MovieMapper::toDTO);

    return movieDto;
  };
};
