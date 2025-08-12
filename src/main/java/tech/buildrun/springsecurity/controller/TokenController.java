package tech.buildrun.springsecurity.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.buildrun.springsecurity.controller.dto.LoginRequest;
import tech.buildrun.springsecurity.controller.dto.LoginResponse;
import tech.buildrun.springsecurity.entities.User;
import tech.buildrun.springsecurity.service.AuthService;
import tech.buildrun.springsecurity.service.JwtTokenService;


@RestController
@RequiredArgsConstructor
public class TokenController {
    private final AuthService authService;
    private final JwtTokenService jwtTokenService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody
            LoginRequest loginRequest
    ){
        User user = authService.authenticate(
                loginRequest,
                bCryptPasswordEncoder
        );
        String jwtValue = jwtTokenService.generateAccessToken(user);
        return ResponseEntity.ok(
                new LoginResponse(
                        jwtValue,
                        jwtTokenService.getExpiresIn()
                ));
    }
}
