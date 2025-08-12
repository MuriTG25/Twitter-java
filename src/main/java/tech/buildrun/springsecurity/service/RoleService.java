package tech.buildrun.springsecurity.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tech.buildrun.springsecurity.entities.Role;
import tech.buildrun.springsecurity.repository.RoleRepository;

@Service
@AllArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;
    public Role findRoleByName(String roleName){
        return roleRepository
                .findByName(roleName)
                .orElseThrow(
                        () -> new ResponseStatusException(
                                HttpStatus.UNPROCESSABLE_ENTITY
                        )
                )
                ;
    }
}
