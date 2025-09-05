package com.kumar.Movie_booking_Application.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kumar.Movie_booking_Application.DTO.BookingDTO;
import com.kumar.Movie_booking_Application.Entity.Booking;
import com.kumar.Movie_booking_Application.Entity.BookingStatus;
import com.kumar.Movie_booking_Application.Entity.Show;
import com.kumar.Movie_booking_Application.Entity.Theater;
import com.kumar.Movie_booking_Application.Entity.User;
import com.kumar.Movie_booking_Application.Repository.BookingRepo;
import com.kumar.Movie_booking_Application.Repository.ShowRepo;
import com.kumar.Movie_booking_Application.Repository.TheaterRepo;
import com.kumar.Movie_booking_Application.Repository.UserRepo;





@Service
public class BookingService {
    @Autowired
    private BookingRepo bookingRepo;
    @Autowired
    private ShowRepo showRepo;
    @Autowired
    private TheaterRepo theaterRepo;

    @Autowired
    private UserRepo userRepo;

    public Booking createBooking(BookingDTO bookingDTO){
        
        int NumOfSeatsAvailable = TheaterCapacity(bookingDTO.getShowId()) - NumberOfSeatsOccupiedForThatShow(bookingDTO.getShowId());
        if(NumOfSeatsAvailable < bookingDTO.getNumberOfSeats()) {
            throw new RuntimeException("Selected seats exceeded the number of seats available");
        }

        if(bookingDTO.getSeatNumbers().size()!= bookingDTO.getNumberOfSeats()) {
            throw new RuntimeException("Number of seats and seatNumbers are not equal");
        }
        if(!ValidateSeatNumbers(bookingDTO.getShowId(),bookingDTO.getSeatNumbers())){
            throw new RuntimeException("Cannot select occupied seats");
        }
         
        Show show = showRepo.findById(bookingDTO.getShowId())
                            .orElseThrow(()-> new RuntimeException("No show Found"));

        User user = userRepo.findById(bookingDTO.getUserId())
                            .orElseThrow(()->new RuntimeException("No user found"));
 

        Booking booking = new Booking();
        booking.setBookingPrice(bookingDTO.getNumberOfSeats()*show.getPrice() );
        booking.setBookingTime(LocalDateTime.now());
        booking.setSeatNumbers(bookingDTO.getSeatNumbers());
        // booking.setBookingPrice(null);
        booking.setNumberOfSeats(bookingDTO.getNumberOfSeats());
        booking.setStatus(BookingStatus.PENDING);
        booking.setShow(show);
        booking.setUser(user);
       

        // if(NotCancelledSeatNumbers(bookingDTO.getShowId()).contains(bookingDTO.getSeatNumbers())){
            return bookingRepo.save(booking);
        // }
    }

    public int TheaterCapacity(Long showId){
        
        Show show = showRepo.findById(showId)
                            .orElseThrow(()-> new RuntimeException("No show Found"));

        Theater theater = show.getTheater();
        return theater.getTheaterCapacity();

    }
    


    public int NumberOfSeatsOccupiedForThatShow(Long showId){

        Show show = showRepo.findById(showId)
                            .orElseThrow(()-> new RuntimeException("No show Found"));

        List<Booking> occupied = show.getBookings().stream()
                                    .filter(booking -> booking.getStatus() != BookingStatus.CANCELLED)
                                    .collect(Collectors.toList());

       return  occupied.stream()
            .mapToInt(booking -> booking.getNumberOfSeats())
            .sum();



    }
    

    public Set<String> NotCancelledSeatNumbers(Long showId){
        Show show = showRepo.findById(showId)
                            .orElseThrow(()-> new RuntimeException("No show Found"));

       return show.getBookings().stream()
        .filter(booking -> booking.getStatus() != BookingStatus.CANCELLED)
        .flatMap(booking -> booking.getSeatNumbers().stream())  // flatten seat numbers
        .collect(Collectors.toSet());
    }

    public boolean ValidateSeatNumbers(Long showId , List<String> seatNumbers){
        List<String> DuplicateSeats = seatNumbers.stream().filter(seat -> NotCancelledSeatNumbers(showId).contains(seat))
                                                    .collect(Collectors.toList());
        if(DuplicateSeats.size() > 0) return false;
        else return true;
    }

    public List<Booking> getUserBookings(Long id){

       return bookingRepo.findByUserId(id);

    }
    
    public List<Booking> getShowBookings(Long id){
        return bookingRepo.findByShowId(id);
    }

    public Booking confirmBooking(Long bookingId){
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(()-> new RuntimeException("Booking not found"));

        if(booking.getStatus()!=BookingStatus.PENDING){
            throw new RuntimeException("Booking is not pending");
        }
        //Payment process
        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepo.save(booking);
    }

   public Booking cancelBooking(Long bookingId) {

        Booking booking = bookingRepo.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));

        LocalDateTime showTime = booking.getShow().getShowTime();
        LocalDateTime now = LocalDateTime.now();

        // Prevent cancellation if the show is less than 30 minutes away
        if (Duration.between(now, showTime).toMinutes() < 30) {
            throw new RuntimeException("Cannot cancel booking within 30 minutes of showtime");
        }
        if(booking.getStatus() == BookingStatus.CANCELLED){
            throw new RuntimeException("Booking is already");
        }
        // Set booking status to CANCELLED
        booking.setStatus(BookingStatus.CANCELLED);

            return bookingRepo.save(booking);  
    }

    public List<Booking> getAllBookingsByStatus(BookingStatus status){
        // return bookingRepo.findAll().stream().filter((booking)->booking.getStatus() == status).collect(Collectors.toList());

        return bookingRepo.findByStatus(status);
    }



}