package br.com.eliassajunior.authentication.service.auth;

import br.com.eliassajunior.authentication.entity.User;
import br.com.eliassajunior.authentication.service.auth.input.LoginInput;
import br.com.eliassajunior.authentication.service.auth.output.LoginOutput;
import br.com.eliassajunior.authentication.service.auth.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginUseCase {

  private final AuthenticationManager authenticationManager;
  private final TokenService tokenService;

  public LoginOutput execute(LoginInput input) {
    try {
      var authentication = new UsernamePasswordAuthenticationToken(input.email(), input.password());
      var authenticated = this.authenticationManager.authenticate(authentication);

      var user = (User) authenticated.getPrincipal();
      var token = this.tokenService.builderToken(user.getId());

      return new LoginOutput(token, user.getName());
    } catch (BadCredentialsException exception) {
      throw new BadCredentialsException(exception.getMessage() + ".");
    }
  }
}
