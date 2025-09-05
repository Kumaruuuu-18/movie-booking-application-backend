package com.kumar.Movie_booking_Application.Service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kumar.Movie_booking_Application.Repository.UserRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService{

    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       return userRepo.findByUsername(username).orElseThrow(()-> new RuntimeException("No user found"));
    }

}
