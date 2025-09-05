package com.kumar.Movie_booking_Application.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kumar.Movie_booking_Application.DTO.ShowDTO;
import com.kumar.Movie_booking_Application.Entity.Booking;
import com.kumar.Movie_booking_Application.Entity.Movie;
import com.kumar.Movie_booking_Application.Entity.Show;
import com.kumar.Movie_booking_Application.Entity.Theater;
import com.kumar.Movie_booking_Application.Repository.MovieRepo;
import com.kumar.Movie_booking_Application.Repository.ShowRepo;
import com.kumar.Movie_booking_Application.Repository.TheaterRepo;
@Service
public class ShowService {
    @Autowired
    private ShowRepo showRepo;

    @Autowired
    private TheaterRepo theaterRepo;

    @Autowired
    private MovieRepo movieRepo;

    public Show addShow(ShowDTO showDTO) {
        Movie movie = movieRepo.findById(showDTO.getMovieId())
                                .orElseThrow(() -> new RuntimeException("No Movie found with movieId " + showDTO.getMovieId()));
        
        Theater theater = theaterRepo.findById(showDTO.getTheaterId())
                                     .orElseThrow(() -> new RuntimeException("No Theater found with theaterId " + showDTO.getTheaterId()));

        Show show = new Show();
        show.setMovie(movie);
        show.setTheater(theater);
        show.setPrice(showDTO.getPrice());
        show.setShowTime(showDTO.getShowTime());
        return showRepo.save(show);

    }


    public List<Show> getAllShows(){
        return showRepo.findAll();
    }

    public List<Show> getAllShowsByMovie(Long movieId){
        Optional<List<Show>> Box = showRepo.findByMovieId(movieId);

        if(Box.isPresent()){    
            return Box.get();

        }
        else{
            throw new RuntimeException("No shows found for the movieId" + movieId);
        }


    }
    public List<Show> getAllShowsByTheater(Long theaterId){
        Optional<List<Show>> Box = showRepo.findByTheaterId(theaterId);

        if(Box.isPresent()){    
            return Box.get();

        }
        else{
            throw new RuntimeException("No shows found for the theaterId" + theaterId);
        }


    }

    public Show updateShow(Long id , ShowDTO showDTO){
        Show show = showRepo.findById(id).orElseThrow(()-> new RuntimeException("No shows foound for the Id" + id));
        Movie movie = movieRepo.findById(showDTO.getMovieId())
                                .orElseThrow(() -> new RuntimeException("No Movie found with movieId " + showDTO.getMovieId()));
        
        Theater theater = theaterRepo.findById(showDTO.getTheaterId())
                                     .orElseThrow(() -> new RuntimeException("No Theater found with theaterId " + showDTO.getTheaterId()));


        show.setMovie(movie);
        show.setTheater(theater);
        show.setPrice(showDTO.getPrice());
        show.setShowTime(showDTO.getShowTime());

        return showRepo.save(show);
    }

    public void deleteShow(Long id){
        if(!showRepo.existsById(id)){
            throw new RuntimeException("No show available for the id " + id);
        }

        List<Booking> bookings = showRepo.findById(id).get().getBookings();
        if(!bookings.isEmpty()) {
            throw new RuntimeException("Show cannot be cancelled as there are users with existing bookings ");

        }
        showRepo.deleteById(id);

    }

}