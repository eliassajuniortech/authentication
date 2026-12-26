package br.com.eliassajunior.authentication.service.auth.security;

import br.com.eliassajunior.authentication.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenFilter extends OncePerRequestFilter {

  private final TokenService tokenService;
  private final UserRepository userRepository;

  @Override
  protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain) throws ServletException, IOException {
    if (request.getCookies() != null) {

      var accessToken = Arrays.stream(request.getCookies())
              .filter(cookie -> cookie.getName().equals("access_token"))
              .map(cookie -> cookie.getValue())
              .findFirst()
              .orElse(null);

      if (accessToken != null && !accessToken.isBlank()) {
        if (this.tokenService.validateToken(accessToken)) {
          var claims = this.tokenService.getClaims(accessToken);

          var user = this.userRepository.findById(UUID.fromString(claims.getSubject())).orElse(null);
          if (user != null) {

            var authenticaded = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authenticaded);
          }
        }
      }
    }
    filterChain.doFilter(request, response);
  }
}
