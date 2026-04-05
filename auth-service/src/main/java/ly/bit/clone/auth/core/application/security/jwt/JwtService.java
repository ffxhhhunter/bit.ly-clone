package ly.bit.clone.auth.core.application.security.jwt;

import ly.bit.clone.auth.core.infrastructure.config.AuthServiceProperties;
import ly.bit.clone.auth.core.infrastructure.web.dto.JwtAuthDto;
import ly.bit.clone.auth.core.application.exception.LoginRequiredException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwtService {
    private final AuthServiceProperties authServiceProperties;

    public JwtAuthDto createJwtAuthDto(String username) {
        return new JwtAuthDto(
                createJwtToken(username),
                createRefreshToken(username)
        );
    }

    public JwtAuthDto authorize(JwtAuthDto jwtAuthDtoRequest) {
        if (isTokenValid(jwtAuthDtoRequest.jwtToken())) {
            return jwtAuthDtoRequest;
        }

        if (isTokenValid(jwtAuthDtoRequest.refreshToken())) {
            String username = getUsernameFromToken(jwtAuthDtoRequest.jwtToken());
            String newJwtToken = createJwtToken(username);
            return new JwtAuthDto(newJwtToken, jwtAuthDtoRequest.refreshToken());
        }

        throw new LoginRequiredException("Login required");
    }

    private String getUsernameFromToken(String jwtToken) {
        return getPayload(jwtToken).getSubject();
    }

    private boolean isTokenValid(String jwtToken) {
        return getPayload(jwtToken).getExpiration().before(Date.from(Instant.now()));
    }

    private String createJwtToken(String username) {
        Duration duration = authServiceProperties.getSecurity().getJwtTokenExpiration();
        return generateToken(duration, username);
    }

    private String createRefreshToken(String username) {
        Duration duration = authServiceProperties.getSecurity().getRefreshTokenExpiration();
        return generateToken(duration, username);
    }

    private Claims getPayload(String jwtToken) {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(jwtToken)
                .getPayload();
    }

    private String generateToken(Duration expiration, String subject) {
        Date expirationDate = Date.from(LocalDateTime.now()
                .plus(expiration)
                .atZone(ZoneId.systemDefault())
                .toInstant());
        return Jwts.builder()
                .subject(subject)
                .expiration(expirationDate)
                .signWith(getSignKey())
                .compact();
    }

    private SecretKey getSignKey() {
        String secretKey = authServiceProperties.getSecurity().getJwtTokenSecretKey();
        byte[] bytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(bytes);
    }
}
