package com.product_search.product_search.security;

import com.product_search.product_search.config.JwtConfig;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtProvider {

    private final JwtConfig jwtConfig;

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtConfig.getSecret()));
    }

    public String generateToken(String loginId) {
        return Jwts.builder()    .subject(loginId)    .issuedAt(new Date())    .expiration(new Date(System.currentTimeMillis() + jwtConfig.getExpiration()))    .signWith(getSecretKey())    .compact();
    }

    public String getLoginId(String token) {
        return Jwts.parser()    .verifyWith(getSecretKey())    .build()    .parseSignedClaims(token)    .getPayload()    .getSubject();
    }

    public boolean validateToken(String token) {
        try {Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token);return true;
        } catch (Exception e) {return false;
        }
    }
}
