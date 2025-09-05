package com.kumar.Movie_booking_Application.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kumar.Movie_booking_Application.DTO.BookingDTO;
import com.kumar.Movie_booking_Application.Entity.Booking;
import com.kumar.Movie_booking_Application.Entity.BookingStatus;
// import com.kumar.Movie_booking_Application.Repository.BookingRepo;
import com.kumar.Movie_booking_Application.Service.BookingService;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    @Autowired
    private BookingService bookingService;

    @PostMapping("/createbooking")
    public ResponseEntity<Booking> createBooking(@RequestBody BookingDTO bookingDTO){
        return ResponseEntity.ok(bookingService.createBooking(bookingDTO));
    }

    @GetMapping("/getuserbookings/{id}")
    public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getUserBookings(id));
    }

    @GetMapping("/getshowbookings/{id}")
    public ResponseEntity<List<Booking>> getShowBookings(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getShowBookings(id));
    }


    @PutMapping("/cancelbooking/{id}")
    public ResponseEntity<Booking> cancelBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }

    @PutMapping("/confirmbooking/{id}")
    public ResponseEntity<Booking> confirmBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.confirmBooking(id));
    }


    @GetMapping("/getallbookingsbystatus/{status}")
    public ResponseEntity<List<Booking>> getAllBookingsByStatus(@PathVariable BookingStatus Status){
         return ResponseEntity.ok(bookingService.getAllBookingsByStatus(Status));
    }
    

}
