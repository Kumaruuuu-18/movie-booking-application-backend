package com.kumar.Movie_booking_Application.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service 
public class JwtService {
    
    @Value("${jwt.secretkey}")
    private String secretkey;
    
    @Value("${jwt.expiration}")
    private Long jwtExpiration;

    public String extractUsername(String jwtToken){
        //claims -> payload 
        return extractClaim(jwtToken,Claims::getSubject);







    }

}
