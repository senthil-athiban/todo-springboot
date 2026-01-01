package com.example.demo.service;

import com.example.demo.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {
    private static final String SECRET_KEY = "my-super-secret-key-my-super-secret-key";

    public String generateToken(User user) {
        String jwt = Jwts.builder().
                setSubject(user.getId().toString()).
                setIssuedAt(new Date()).
                setExpiration(new Date(System.currentTimeMillis() + 86400000)).
                signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes())).
                compact();
        return jwt;
    }

    public UUID verifyToken(String token) {
        String userID = Jwts.parserBuilder().setSigningKey(SECRET_KEY.getBytes())
                .build().parseClaimsJws(token).getBody().getSubject();
        return UUID.fromString(userID);
    }
}
