package br.com.eliassajunior.authentication.controller.user;

import br.com.eliassajunior.authentication.controller.user.request.CreateUserRequest;
import br.com.eliassajunior.authentication.controller.user.request.UpdateUserNameRequest;
import br.com.eliassajunior.authentication.controller.user.response.UserResponse;
import br.com.eliassajunior.authentication.entity.User;
import br.com.eliassajunior.authentication.service.user.CreateUserService;
import br.com.eliassajunior.authentication.service.user.FindUserService;
import br.com.eliassajunior.authentication.service.user.RemoveUserService;
import br.com.eliassajunior.authentication.service.user.UpdateUserNameService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

  private final CreateUserService createUserService;
  private final FindUserService findUserService;
  private final UpdateUserNameService updateUserNameService;
  private final RemoveUserService removeUserService;

  @PostMapping
  public ResponseEntity<UserResponse> save(@Valid @RequestBody CreateUserRequest request) {
    var output = this.createUserService.execute(request.toInput());

    return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(output));
  }

  @GetMapping
  public ResponseEntity<UserResponse> findOne(@AuthenticationPrincipal User user) {
    var output = this.findUserService.execute(user.getId());

    return ResponseEntity.status(HttpStatus.OK).body(UserResponse.from(output));
  }

  @PatchMapping
  public ResponseEntity<UserResponse> updateName(@AuthenticationPrincipal User user, @Valid @RequestBody UpdateUserNameRequest request) {
    var output = this.updateUserNameService.execute(user.getId(), request.toInput());

    return ResponseEntity.status(HttpStatus.OK).body(UserResponse.from(output));
  }

  @DeleteMapping
  public ResponseEntity<UserResponse> delete(@AuthenticationPrincipal User user) {
    this.removeUserService.execute(user.getId());

    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
  }
}
