package com.kumar.Movie_booking_Application.Service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kumar.Movie_booking_Application.DTO.LoginRequestDTO;
import com.kumar.Movie_booking_Application.DTO.LoginResponseDTO;
import com.kumar.Movie_booking_Application.DTO.RegisterRequestDTO;
import com.kumar.Movie_booking_Application.Entity.User;
import com.kumar.Movie_booking_Application.Repository.UserRepo;

@Service
public class AuthenticationService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;


    public User registerNormalUser(RegisterRequestDTO registorRequestDTO){

       if (userRepo.findByUsername(registorRequestDTO.getUsername()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        

        Set<String> roles = new HashSet<String>();
        roles.add("ROLE_USER");

        User user = new User();
        user.setUsername(registorRequestDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registorRequestDTO.getPassword()));
        user.setEmail(registorRequestDTO.getEmail());
        user.setRoles(roles);
       
        return userRepo.save(user);

    }

    public User registerAdminUser(RegisterRequestDTO registorRequestDTO){

       if (userRepo.findByUsername(registorRequestDTO.getUsername()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        

        Set<String> roles = new HashSet<String>();
        roles.add("ROLE_USER");
        roles.add("ROLE_ADMIN");

        User user = new User();
        user.setUsername(registorRequestDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registorRequestDTO.getPassword()));
        user.setEmail(registorRequestDTO.getEmail());
        user.setRoles(roles);
       
        return userRepo.save(user);

    }


    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO){

        User user = userRepo.findByUsername(loginRequestDTO.getUsername()).orElseThrow(()-> new RuntimeException("No user Found"));

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
        );

        String jwtToken = jwtService.generateToken(user);

        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        loginResponseDTO.setJwtToken(jwtToken);
        loginResponseDTO.setRoles(user.getRoles());
        loginResponseDTO.setUsername(loginRequestDTO.getUsername());

        return loginResponseDTO;




    }



}
