
package com.miempresa.gestionusuarios.service;

import com.miempresa.gestionusuarios.dto.CreateUserRequest;
import com.miempresa.gestionusuarios.dto.UserDTO;
import com.miempresa.gestionusuarios.entity.UserEntity;
import com.miempresa.gestionusuarios.exception.UserNotFoundException;
import com.miempresa.gestionusuarios.mapper.UserMapper;
import com.miempresa.gestionusuarios.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio que contiene la lógica de negocio para usuarios.
 */
@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Crea un usuario nuevo validando unicidad de username/email y hasheando la contraseña.
     */
    @Transactional
    public UserDTO createUser(CreateUserRequest req) {
        repo.findByUsername(req.getUsername()).ifPresent(u -> {
            throw new IllegalArgumentException("Username ya existe: " + req.getUsername());
        });
        repo.findByEmail(req.getEmail()).ifPresent(u -> {
            throw new IllegalArgumentException("Email ya registrado: " + req.getEmail());
        });

        UserEntity entity = new UserEntity();
        entity.setUsername(req.getUsername());
        entity.setEmail(req.getEmail());
        entity.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        UserEntity saved = repo.save(entity);
        return UserMapper.toDTO(saved);
    }

    /**
     * Lista todos los usuarios (DTOs).
     */
    @Transactional(readOnly = true)
    public List<UserDTO> listAll() {
        return repo.findAll().stream().map(UserMapper::toDTO).toList();
    }

    /**
     * Obtiene un usuario por id, lanza UserNotFoundException si no existe.
     */
    @Transactional(readOnly = true)
    public UserDTO getById(Long id) {
        return repo.findById(id).map(UserMapper::toDTO).orElseThrow(() -> new UserNotFoundException(id));
    }
}
