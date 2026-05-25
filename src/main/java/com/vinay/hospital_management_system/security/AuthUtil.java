package com.vinay.hospital_management_system.security;
import com.vinay.hospital_management_system.entity.User;
import com.vinay.hospital_management_system.repository.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
@Slf4j
@RequiredArgsConstructor
public class AuthUtil {
    private final UserRepository userRepository;

    @Value("${jwt.secretKey}")
    private String secretKey;

    public SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateAccessToken(User user) {
//        return Jwts.builder()
//                .subject(user.getUsername())
//                .claim("userId",user.getId().toString())
//                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis() + 1000*60*10))
//                .signWith(getSecretKey())
//                .compact();
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("userId", user.getId().toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 20))
                .signWith(getSecretKey())
                .compact();
    }

    public String getUserNameFromToken(String jwtToken) {

        Claims claims = Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(jwtToken)
                .getPayload();
        return claims.getSubject();

    }
}
