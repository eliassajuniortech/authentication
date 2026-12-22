package br.com.eliassajunior.authentication.controller.user;

import br.com.eliassajunior.authentication.controller.user.request.CreateUserRequest;
import br.com.eliassajunior.authentication.controller.user.response.UserResponse;
import br.com.eliassajunior.authentication.service.user.CreateUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

  private final CreateUserService createUserService;

  @PostMapping
  public ResponseEntity<UserResponse> save(@Valid @RequestBody CreateUserRequest request) {
    var output = this.createUserService.execute(request.toInput());

    return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(output));
  }
}
