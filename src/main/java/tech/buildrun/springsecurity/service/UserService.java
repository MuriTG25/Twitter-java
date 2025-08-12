package tech.buildrun.springsecurity.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tech.buildrun.springsecurity.controller.dto.CreateUserDto;
import tech.buildrun.springsecurity.entities.Role;
import tech.buildrun.springsecurity.entities.User;
import tech.buildrun.springsecurity.factory.UserFactory;
import tech.buildrun.springsecurity.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private ResponseStatusException responseStatusException(
            HttpStatusCode statusCode
    ){
        return new ResponseStatusException(statusCode);
    }

    public void createUser(
            CreateUserDto userDto,
            BCryptPasswordEncoder bCryptPasswordEncoder,
            Role role
    ){
        Optional<User> userFromDb = userRepository.findByUsername(userDto.username());
        if(userFromDb.isPresent()){
            throw responseStatusException(HttpStatus.UNPROCESSABLE_ENTITY);
        }
        User user = UserFactory.create(
                userDto.username(),
                userDto.password(),
                role,
                bCryptPasswordEncoder
        );
        userRepository.save(user);
    }
    public List<User> listUsers(){
        return userRepository.findAll();
    }

    public User getUserById(UUID id){
        return userRepository.findById(id).orElseThrow(
                ()-> responseStatusException(HttpStatus.UNPROCESSABLE_ENTITY)
        );
    }

    public void loggedUserIsOwnerTweetOrAdmin(
            UUID tokenId,
            UUID tweetId
    ){
        if(!this.isUserAdmin(tokenId) && !tokenId.equals(tweetId)){
            throw responseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    public boolean isUserAdmin(
            UUID id
    ){
        return this.getUserById(id).getRoles().stream().anyMatch(role ->
             role.getName().equalsIgnoreCase(Role.Values.ADMIN.name())
        );
    }
}
