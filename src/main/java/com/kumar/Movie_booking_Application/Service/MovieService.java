package com.kumar.Movie_booking_Application.Service;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kumar.Movie_booking_Application.DTO.MovieDTO;
import com.kumar.Movie_booking_Application.Entity.Movie;
import com.kumar.Movie_booking_Application.Repository.MovieRepo;
@Service
public class MovieService {
    @Autowired
    private MovieRepo movieRepo;

    public Movie addMovie(MovieDTO movieDTO) {
        Movie movie = new Movie();
        movie.setName(movieDTO.getName());
        movie.setGenre(movieDTO.getGenre());
        movie.setLanguage(movieDTO.getLanguage());
        movie.setDescription(movieDTO.getDescription());
        movie.setDuration(movieDTO.getDuration());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        return movieRepo.save(movie);
    }

    public List<Movie> getAllMovies(){
        return movieRepo.findAll();
    }
    
    public List<Movie> getMoviesByGenre(String genre){
        Optional<List<Movie>> Box = movieRepo.findByGenre(genre);
        if(Box.isPresent()){
            return Box.get();
        }
        else throw new RuntimeException("No movies found for genre "+ genre);
    }
    public List<Movie> getMoviesByLanguage(String language){
        Optional<List<Movie>> Box = movieRepo.findByLanguage(language);
        if(Box.isPresent()){
            return Box.get();
        }
        else throw new RuntimeException("No movies found for language "+ language);
    }
    public List<Movie> getMoviesByTitle(String title){
        Optional<List<Movie>> Box = movieRepo.findByName(title);
        if(Box.isPresent()){
            return Box.get();
        }
        else throw new RuntimeException("No movies found for title "+ title);
    }

    public Movie updateMovie(Long id,MovieDTO movieDTO){

        Movie movie = movieRepo.findById(id)
            .orElseThrow(()-> new RuntimeException("No Movie found for the id " + id));
            movie.setName(movieDTO.getName());
            movie.setGenre(movieDTO.getGenre());
            movie.setLanguage(movieDTO.getLanguage());
            movie.setDescription(movieDTO.getDescription());
            movie.setDuration(movieDTO.getDuration());
            movie.setReleaseDate(movieDTO.getReleaseDate());
            return movieRepo.save(movie);
    }

    public void deleteMovie(Long id){
        movieRepo.deleteById(id);
    }
}
