
package com.miempresa.gestionusuarios;

import com.miempresa.gestionusuarios.dto.CreateUserRequest;
import com.miempresa.gestionusuarios.entity.UserEntity;
import com.miempresa.gestionusuarios.repository.UserRepository;
import com.miempresa.gestionusuarios.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class UserServiceTest {

    @Mock
    private UserRepository repo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService service;

    public UserServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void createUser_success() {
        CreateUserRequest req = new CreateUserRequest();
        req.setUsername("juan");
        req.setEmail("juan@example.com");
        req.setPassword("password123");

        when(repo.findByUsername("juan")).thenReturn(Optional.empty());
        when(repo.findByEmail("juan@example.com")).thenReturn(Optional.empty());

        UserEntity saved = new UserEntity();
        saved.setId(1L);
        saved.setUsername("juan");
        saved.setEmail("juan@example.com");

        when(passwordEncoder.encode(any())).thenReturn("HASH");
        when(repo.save(any())).thenReturn(saved);

        var dto = service.createUser(req);
        assertEquals(1L, dto.getId());
        assertEquals("juan", dto.getUsername());
    }
}
