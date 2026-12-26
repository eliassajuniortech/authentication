package br.com.eliassajunior.authentication.service.auth.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenService {

  @Value("${spring.security.jwt.secret}")
  private String secret;

  @Value("${spring.security.jwt.expiration}")
  private Long expiresIn;

  public String builderToken(UUID id) {
    var now = new Date();
    var expiration = new Date(now.getTime() + expiresIn);

    return Jwts.builder()
            .subject(id.toString())
            .issuedAt(now)
            .expiration(expiration)
            .signWith(this.generateKey())
            .compact();
  }

  public Claims getClaims(String token) {
    return Jwts.parser()
            .verifyWith(this.generateKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();

  }

  public boolean validateToken(String token) {
    try {
      this.getClaims(token);

      return true;
    } catch (JwtException | IllegalArgumentException exception) {
      return false;
    }
  }

  private SecretKey generateKey() {
    return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
  }
}
