package com.kumar.Movie_booking_Application.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kumar.Movie_booking_Application.DTO.TheaterDTO;
import com.kumar.Movie_booking_Application.Entity.Theater;
import com.kumar.Movie_booking_Application.Service.TheaterService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/api/theater")
public class TheaterController {
    @Autowired
    private TheaterService theaterService;



    @PostMapping("/addtheater")
    @PreAuthorize("hasrole('ADMIN')")
    public ResponseEntity<Theater> addTheater(@RequestBody TheaterDTO theaterDTO){
        return ResponseEntity.ok(theaterService.addTheater(theaterDTO));
    }

    @GetMapping("/gettheaterbylocation")
    public ResponseEntity<List<Theater>> getTheaterByLocation(@RequestParam String location){
        return ResponseEntity.ok(theaterService.getTheaterByLocation(location));
    }
    @PutMapping("/updatetheater/{id}")
    @PreAuthorize("hasrole('ADMIN')")
    public ResponseEntity<Theater> updateTheater(@RequestBody TheaterDTO theaterDTO ,@PathVariable Long id){
        
        return ResponseEntity.ok(theaterService.updateTheater(theaterDTO,id));
    }

    @DeleteMapping("/deletetheater/{id}")
    @PreAuthorize("hasrole('ADMIN')")
    public ResponseEntity<Void> deleteTheater(@PathVariable Long id){
        theaterService.deleteTheater(id);
        return ResponseEntity.ok().build();
    }

}
