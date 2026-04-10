package com.app.movies.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MovieResponseDTO {

  private Long id;
  
  private String title;

  private int year;

  private String director;

  private String gender;

  private String synopsis;
}
