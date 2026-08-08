package clone.slack.controller.auth;

import clone.slack.dto.auth.LoginRequest;
import clone.slack.dto.auth.LoginResponse;
import clone.slack.dto.auth.RegisterUserRequest;
import clone.slack.entity.common.ApiResponse;
import clone.slack.entity.user.User;
import clone.slack.repository.user.UserRepository;
import clone.slack.security.JwtTokenProvider;
import clone.slack.security.SecurityConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtTokenProvider tokenProvider;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private SecurityConfig securityConfig;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> authenticateUser(@RequestBody LoginRequest loginRequest) {
        User user;
        if(userRepository.findByEmail(loginRequest.getEmail()).isEmpty()) {
            return ResponseEntity.ok(ApiResponse.error(null,"You’re not registered yet. Please register to continue."));
        }
        try {
            AuthenticationManager manager = securityConfig.userAuthManager(securityConfig.userAuthProvider());
            Authentication auth = manager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
            );
            user = (User) auth.getPrincipal();
            String role = user.getAuthorities().stream().findFirst().get().getAuthority();
            String token = tokenProvider.createToken(user.getEmail(), role);
            LoginResponse responseDTO = new LoginResponse(token, user.getName(), user.getEmail(), role);
            return ResponseEntity.ok(ApiResponse.success(responseDTO));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.ok(ApiResponse.error("Invalid username/password"));
        } catch (AuthenticationException ex) {
            return ResponseEntity.ok(ApiResponse.success("Authentication failed: "+ ex.getMessage()));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> registerUser(@RequestBody RegisterUserRequest registerRequest) {
        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            return ResponseEntity.ok(ApiResponse.error(null,"Email id already exists"));
        }
        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setName(registerRequest.getName());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole("USER");
        user = userRepository.save(user);
        return ResponseEntity.ok(ApiResponse.success(user,"User registered"));
    }

}
