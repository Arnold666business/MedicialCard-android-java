package com.vsedoctora.patient.auth.infrastructure;

import com.vsedoctora.patient.auth.exception.CustomJWTAuthenticationException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
@Slf4j
public class JwtService {
    @Value("${JWT_SECRET_KEY}")
    private String ACCESS_SECRET_KEY;

    private static final int ACCESS_TOKEN_EXPIRATION_MINUTES = 30;

    private SecretKey getSigningKey(){
        return Keys
                .hmacShaKeyFor(Decoders
                        .BASE64URL.decode(ACCESS_SECRET_KEY));
    }



    public String generateToken(String login, Long id){
        Instant expiration = Instant.now().plus(ACCESS_TOKEN_EXPIRATION_MINUTES, ChronoUnit.MINUTES);

        return Jwts.builder().signWith(getSigningKey())
                .subject(login).claim("patient_id", id).expiration(Date.from(expiration)).compact();
    }


    public boolean validateAccessToken(String token) {
        try {
            Jws<Claims> claimsJws = Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);

            Claims claims = claimsJws.getPayload();
            System.out.println(claims.get("patient_id"));
            System.out.println(claims.getSubject());
            if (claims.getExpiration().before(new Date())) {
                log.warn("ТОКЕН ИСТЕК!!");
                return false;
            }

            return true;
        } catch (ExpiredJwtException ex) {
            log.warn("С ТОКЕНОМ ЧЕТ НЕ ТО: {}", ex.getMessage());
        } catch (UnsupportedJwtException ex) {
            log.error("С ТОКЕНОМ ЧЕТ НЕ ТО: {}", ex.getMessage());
        } catch (MalformedJwtException ex) {
            log.error("С ТОКЕНОМ ЧЕТ НЕ ТО {}", ex.getMessage());
        } catch (SignatureException ex) {
            log.error("С ТОКЕНОМ ЧЕТ НЕ ТО {}", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            log.error("С ТОКЕНОМ ЧЕТ НЕ ТО {}", ex.getMessage());
        } catch (Exception ex) {
            log.error("С ТОКЕНОМ ЧЕТ НЕ ТО {}", ex.getMessage());
        }
        return false;
    }

    public String extractLogin(String token){
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        } catch (Exception ex) {
            throw new CustomJWTAuthenticationException(ex.getMessage());
        }
    }

    public Claims extractClaims(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception ex) {
            System.out.println("Error extracting claims: " + ex);
            return null;
        }
    }


}
