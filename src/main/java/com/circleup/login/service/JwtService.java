package com.circleup.login.service;

import com.circleup.login.config.JwtConfig;
import com.circleup.login.model.AuthUser;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import javax.crypto.SecretKey;
import javax.xml.crypto.Data;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwtService {
    private final JwtConfig jwtconfig ;

//    public JwtService(JwtConfig jwtconfig) {
//        this.jwtconfig = jwtconfig;
//    }
    private SecretKey getSigningKey(){
        String secret= jwtconfig.getSecret();
        byte[] keyBytes= Decoders.BASE64.decode(secret);
        System.out.println("JWT key length: " + keyBytes.length);
        return Keys.hmacShaKeyFor(keyBytes);

    }
    public String generateToken(AuthUser user){
        Date now=new Date();
        return Jwts.builder()
                .subject(user.getUserId())
                .claim("email",user.getEmail())
                .issuedAt(new Date())
                .expiration(new Date(now.getTime()+ jwtconfig.getExpiration()))
                .signWith(getSigningKey(),Jwts.SIG.HS256)
                .compact();
    }
    public String extracyUserId(String token){
        return Jwts.parser().
                verifyWith(getSigningKey())
                .build().parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
    public boolean validateToken(String token){
        try{
            String tokenval=extracyUserId(token);
            return true;
        }
        catch(JwtException | IllegalArgumentException ex){
            return false;
        }

    }

}
