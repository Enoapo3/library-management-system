package com.turkcell.intro.web.core.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    
    // JWT imzalama anahtarı (gerçek uygulamada daha güvenli bir şekilde saklanmalı)
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    
    // Token geçerlilik süresi (10 saat)
    private final long validityInMilliseconds = 10 * 60 * 60 * 1000;
    
    /**
     * Verilen kullanıcı adı ile JWT token oluşturur
     */
    public String generateToken(String email) {
        Claims claims = Jwts.claims().setSubject(email);
        
        Date now = new Date();
        Date validity = new Date(now.getTime() + validityInMilliseconds);
        
        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(now)
                .setExpiration(validity)
                .signWith(key)
                .compact();
    }
    
    /**
     * Token'dan kullanıcı adını (email) alır
     */
    public String getEmailFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    
    /**
     * Token'ın geçerlilik süresini kontrol eder
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Token'ın süresinin dolup dolmadığını kontrol eder
     */
    private boolean isTokenExpired(String token) {
        Date expiration = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new Date());
    }
}