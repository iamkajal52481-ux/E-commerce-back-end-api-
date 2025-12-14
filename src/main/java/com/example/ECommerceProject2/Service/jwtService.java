package com.example.ECommerceProject2.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

    @Service
    public class jwtService {

        // IMPORTANT: Replace with a secret key of at least 256 bits (32 characters)
        private static final String SECRET_KEY = "TaK+HaV^uvCHEFsEVfypW#7g9^k*Z8$V";
        private static final long JWT_EXPIRATION_MS = 1000 * 60 * 60 * 24; // 24 hours

        // --- Extraction Methods ---

        public String extractUsername(String token) {
            return extractClaim(token, Claims::getSubject);
        }

        public Date extractExpiration(String token) {
            return extractClaim(token, Claims::getExpiration);
        }

        public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
            final Claims claims = extractAllClaims(token);
            return claimsResolver.apply(claims);
        }

        private Claims extractAllClaims(String token) {
            return Jwts
                    .parser()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

        }

        // --- Validation and Creation ---

        private Boolean isTokenExpired(String token) {
            return extractExpiration(token).before(new Date());
        }

        public Boolean validateToken(String token, UserDetails userDetails) {
            final String username = extractUsername(token);
            return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
        }

        // Generates token by including UserDetails' authorities (roles)
        public String generateToken(UserDetails userDetails) {
            Map<String, Object> claims = new HashMap<>();

            // **KEY FOR ROLE-BASED AUTH**: Add authorities as a claim
            // Convert GrantedAuthority to String for serialization
            String roles = userDetails.getAuthorities().stream()
                    .map(auth -> auth.getAuthority())
                    .reduce((a, b) -> a + "," + b) // Join roles with a comma
                    .orElse("");

            claims.put("roles", roles); // Or use standard 'aud', 'scope', etc.
            return createToken(claims, userDetails.getUsername());
        }

        private String createToken(Map<String, Object> claims, String subject) {
            return Jwts.builder()
                    .setClaims(claims)
                    .setSubject(subject)
                    .setIssuedAt(new Date(System.currentTimeMillis()))
                    .setExpiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION_MS))
                    .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                    .compact();
        }

        private Key getSigningKey() {
           // byte[] keyBytes = Decoders.BASE64.decode(SECRET);
          //  return Keys.hmacShaKeyFor(keyBytes);
            return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
        }
    }

