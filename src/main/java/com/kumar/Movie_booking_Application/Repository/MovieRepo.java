package com.kumar.Movie_booking_Application.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kumar.Movie_booking_Application.Entity.Movie;

public interface MovieRepo extends JpaRepository<Movie,Long>{

    public Optional<List<Movie>> findByGenre(String genre);

    public Optional<List<Movie>> findByLanguage(String language);

    public Optional<List<Movie>> findByName(String title);

}
