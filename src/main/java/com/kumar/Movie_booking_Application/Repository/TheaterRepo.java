package com.kumar.Movie_booking_Application.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kumar.Movie_booking_Application.Entity.Theater;

@Repository
public interface TheaterRepo extends JpaRepository<Theater,Long> {

    Optional<List<Theater>> findByLocation(String location);

}

