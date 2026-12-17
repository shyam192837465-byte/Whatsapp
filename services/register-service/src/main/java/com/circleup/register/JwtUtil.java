package com.circleup.register;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
@Service


public class JwtUtil{

    private final SecretKey signingKey;
    private final long expiration;

    public JwtUtil(
            @Value("${jwt.secret}") String signingKey,
            @Value("${jwt.expiration-ms:86400000}") long expiration) {
        byte[] keyBytes = Decoders.BASE64.decode(signingKey);
        this.signingKey = Keys.hmacShaKeyFor(keyBytes);
        this.expiration = expiration;
    }


    public String generateToken(User user){
        Date now=new Date();
        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("email",user.getEmail())
                .issuedAt(new Date())
                .expiration(new Date(now.getTime()+expiration))
                .signWith(signingKey,Jwts.SIG.HS256)
                .compact();
    }
    public String extractUserId(String token){
        return Jwts.parser()
                .verifyWith(signingKey)
                .build().parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validateToken(String token){
        try{
            String tokenval=extractUserId(token);
            return true;
        }
        catch(JwtException | IllegalArgumentException ex){
            return false;
        }
    }


}