package tech.buildrun.springsecurity.factory;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import tech.buildrun.springsecurity.entities.Role;
import tech.buildrun.springsecurity.entities.User;

import java.util.Set;

public class UserFactory {
    public static User create(
            String username,
            String rawPassword,
            Role role,
            BCryptPasswordEncoder bCryptPasswordEncoder
    ){
        User user = new User();
        user.setUsername(username);
        user.setPassword(bCryptPasswordEncoder.encode(rawPassword));
        user.setRoles(Set.of(role));
        return user;
    }
}
