package com.kumar.Movie_booking_Application.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kumar.Movie_booking_Application.Entity.Booking;
import com.kumar.Movie_booking_Application.Entity.BookingStatus;

@Repository
public interface BookingRepo extends JpaRepository<Booking,Long> {
    public List<Booking> findByUserId(Long id);
    public List<Booking> findByShowId(Long id);
    public List<Booking> findByStatus(BookingStatus status);
    
}
