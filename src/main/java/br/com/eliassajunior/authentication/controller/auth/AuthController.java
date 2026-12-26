package br.com.eliassajunior.authentication.controller.auth;

import br.com.eliassajunior.authentication.controller.auth.request.LoginRequest;
import br.com.eliassajunior.authentication.controller.auth.response.LoginResponse;
import br.com.eliassajunior.authentication.entity.User;
import br.com.eliassajunior.authentication.service.auth.LoginUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

  public final LoginUseCase loginUseCase;

  @PostMapping("/login")
  public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
    var output = this.loginUseCase.execute(request.toInput());

    var cookie = ResponseCookie.from("access_token", output.token())
            .httpOnly(true)
            .secure(false)
            .maxAge(900)
            .path("/")
            .sameSite("Strict")
            .build();

    return ResponseEntity.status(HttpStatus.OK).header(HttpHeaders.SET_COOKIE, cookie.toString()).body(new LoginResponse("Seja bem vindo, %s.".formatted(output.name())));
  }

  @PostMapping("/logout")
  public ResponseEntity<LoginResponse> logout(@AuthenticationPrincipal User user) {
    var cookie = ResponseCookie.from("access_token", "")
            .httpOnly(true)
            .secure(false)
            .maxAge(0)
            .path("/")
            .sameSite("Strict")
            .build();

    return ResponseEntity.status(HttpStatus.OK).header(HttpHeaders.SET_COOKIE, cookie.toString()).body(new LoginResponse("Volte sempre, %s.".formatted(user.getName())));
  }
}
