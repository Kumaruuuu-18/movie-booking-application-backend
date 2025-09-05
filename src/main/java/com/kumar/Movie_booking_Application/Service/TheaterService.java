package com.kumar.Movie_booking_Application.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kumar.Movie_booking_Application.DTO.TheaterDTO;
import com.kumar.Movie_booking_Application.Entity.Theater;
import com.kumar.Movie_booking_Application.Repository.TheaterRepo;


@Service
public class TheaterService  {
    @Autowired
    private TheaterRepo theaterRepo;


    public Theater addTheater(TheaterDTO theaterDTO) {
       Theater theater = new Theater();
       theater.setTheaterCapacity(theaterDTO.getTheaterCapacity());
       theater.setTheaterName(theaterDTO.getTheaterName());
       theater.setTheaterScreenType(theaterDTO.getTheaterScreenType());
       theater.setTheatreLocation(theaterDTO.getTheatreLocation());
        return theaterRepo.save(theater);
    }

    public List<Theater> getTheaterByLocation (String location){
        Optional<List<Theater>> Box = theaterRepo.findByLocation(location);
        if(Box.isPresent()){
            return Box.get();
        }
        else{
            return Box.orElseThrow( ()-> new RuntimeException("No theater found for that location " + location));
        }
        
        
    }
    public Theater updateTheater(TheaterDTO theaterDTO , Long id){
        
        Theater theater = theaterRepo.findById(id)
                        .orElseThrow(()-> new RuntimeException("No theater found for that id "+ id));
        theater.setTheaterCapacity(theaterDTO.getTheaterCapacity());
        theater.setTheaterName(theaterDTO.getTheaterName());
        theater.setTheaterScreenType(theaterDTO.getTheaterScreenType());
        theater.setTheatreLocation(theaterDTO.getTheatreLocation());
        return theaterRepo.save(theater);

    }
    public void deleteTheater(Long id){
        theaterRepo.deleteById(id);
    }
}
