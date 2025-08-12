package tech.buildrun.springsecurity.service;

import lombok.AllArgsConstructor;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import tech.buildrun.springsecurity.entities.Role;
import tech.buildrun.springsecurity.entities.User;

import java.time.Instant;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class JwtTokenService {
    private final JwtEncoder jwtEncoder;
    private final long expiresIn = 300L;
    public String generateAccessToken(User user){
        Instant now = Instant.now();
        String scopes = user.
                getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.joining(" "));
        JwtClaimsSet claimsSet = JwtClaimsSet.builder()
                .issuer("mybackend")
                .subject(user.getUserId().toString())
                .expiresAt(now.plusSeconds(expiresIn))
                .issuedAt(now)
                .claim("scope",scopes)
                .build();
        return jwtEncoder.encode(JwtEncoderParameters
                .from(claimsSet)
        ).getTokenValue();
    }
    public long getExpiresIn() {
        return expiresIn;
    }
}
