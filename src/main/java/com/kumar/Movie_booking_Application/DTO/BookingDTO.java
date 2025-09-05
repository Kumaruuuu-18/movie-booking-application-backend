package com.kumar.Movie_booking_Application.DTO;

import java.time.LocalDateTime;
import java.util.List;

import com.kumar.Movie_booking_Application.Entity.BookingStatus;

import lombok.Data;

@Data
public class BookingDTO {

    private Integer numberOfSeats;
    private LocalDateTime bookingTime;
    private List<String> seatNumbers;
    private Double bookingPrice;
    private BookingStatus status;
    private Long userId;
    private Long showId;





}
