package com.kumar.Movie_booking_Application.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kumar.Movie_booking_Application.Entity.Movie;
import com.kumar.Movie_booking_Application.Entity.Show;

@Repository
public interface ShowRepo extends JpaRepository<Show,Long>{

    Optional<List<Show>> findByMovieId(Long movieId);

    Optional<List<Show>> findByTheaterId(Long theaterId);


}
