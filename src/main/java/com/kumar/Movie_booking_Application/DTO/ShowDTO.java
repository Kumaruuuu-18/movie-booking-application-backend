package com.kumar.Movie_booking_Application.DTO;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ShowDTO {
    private LocalDateTime showTime; 
    private Double price;
    private Long movieId;
    private Long TheaterId;
}
