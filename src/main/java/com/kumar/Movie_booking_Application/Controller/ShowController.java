package com.kumar.Movie_booking_Application.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kumar.Movie_booking_Application.DTO.ShowDTO;
import com.kumar.Movie_booking_Application.Entity.Show;
import com.kumar.Movie_booking_Application.Service.ShowService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/show")
public class ShowController {
    @Autowired
    private ShowService showService;
    

    @PostMapping("/createShow")
    public ResponseEntity<Show> addShow(@RequestBody ShowDTO showDTO){
        return ResponseEntity.ok(showService.addShow(showDTO));
    }

    @GetMapping("/getallshows")
    public ResponseEntity<List<Show>> getAllShows(){
        return ResponseEntity.ok(showService.getAllShows());
    }
    
    @GetMapping("/getallshowsbymovie/{movieId}")
    public ResponseEntity<List<Show>> getAllShowsByMovie(@PathVariable Long movieId){
        return ResponseEntity.ok(showService.getAllShowsByMovie(movieId));
    }
    
    @GetMapping("/getallshowsbytheater/{theaterId}")
    public ResponseEntity<List<Show>> getAllShowsByTheater(@PathVariable Long theaterId){
        return ResponseEntity.ok(showService.getAllShowsByTheater(theaterId));
    }

    @PutMapping("/updateshow/{id}")
    public ResponseEntity<Show> updateShow(@PathVariable Long id, @RequestBody ShowDTO showDTO) {
       return ResponseEntity.ok(showService.updateShow(id,showDTO));
    }

    @DeleteMapping ("/deleteshow/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id){
        showService.deleteShow(id);
        return ResponseEntity.ok().build(); 
    }
}
