package com.app.movies.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.movies.dto.MovieResponseDTO;

@Service
public interface MovieService {
  //GET
  List<MovieResponseDTO> getAllMovies();
  Optional<MovieResponseDTO> getMovieById(Long id);
  //POST
  //PUT
  //DELETE
};
