package tech.buildrun.springsecurity.service;

import lombok.AllArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import tech.buildrun.springsecurity.controller.dto.LoginRequest;
import tech.buildrun.springsecurity.entities.User;
import tech.buildrun.springsecurity.repository.UserRepository;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private static final BadCredentialsException INVALID_CREDENTIALS =
        new BadCredentialsException("User or Password is invalid");
    public User authenticate(
            LoginRequest loginRequest,
            BCryptPasswordEncoder bCryptPasswordEncoder
    ){
        User user = userRepository.findByUsername(loginRequest.username())
                .orElseThrow(()-> INVALID_CREDENTIALS);
        if(!user.isLoginCorrect(loginRequest,bCryptPasswordEncoder)){
            throw INVALID_CREDENTIALS;
        }
        return user;
    }
}
