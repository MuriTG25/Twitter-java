package tech.buildrun.springsecurity.controller;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.buildrun.springsecurity.controller.dto.CreateUserDto;
import tech.buildrun.springsecurity.entities.Role;
import tech.buildrun.springsecurity.entities.User;
import tech.buildrun.springsecurity.service.RoleService;
import tech.buildrun.springsecurity.service.UserService;

import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    private final RoleService roleService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    @PostMapping("/users")
    @Transactional
    public ResponseEntity<Void> createUser(
            @RequestBody
            CreateUserDto userDto
    ){
        Role role = roleService.findRoleByName(Role.Values.BASIC.name());
        userService.createUser(
                userDto,
                bCryptPasswordEncoder,
                role
                );
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @GetMapping("/users")
    @PreAuthorize("hasAuthority('SCOPE_admin')")
    public ResponseEntity<List<User>> listUsers(){
        List<User> users = userService.listUsers();
        return ResponseEntity.ok(users);
    }
}
