package com.example.habilitations.service;

import com.example.habilitations.dto.CreateUserRequest;
import com.example.habilitations.entity.UserEntity;
import com.example.habilitations.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class UserService {

    @Inject
    private UserRepository userRepository;

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public UserEntity createUser(CreateUserRequest request) {
        if (request.getUsername() == null || request.getUsername().isBlank()) {
            throw new IllegalArgumentException("Le username est obligatoire");
        }

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new IllegalArgumentException("L'email est obligatoire");
        }

        if (userRepository.findByUsername(request.getUsername()) != null) {
            throw new IllegalArgumentException("Ce username existe déjà");
        }

        if (userRepository.findByEmail(request.getEmail()) != null) {
            throw new IllegalArgumentException("Cet email existe déjà");
        }

        UserEntity user = new UserEntity(
                request.getUsername(),
                request.getEmail(),
                true);

        userRepository.save(user);
        return user;
    }

    public UserEntity disableUser(Long id) {
        UserEntity user = userRepository.findById(id);

        if (user == null) {
            throw new IllegalArgumentException("Utilisateur introuvable");
        }

        user.setActive(false);
        return userRepository.update(user);
    }
}