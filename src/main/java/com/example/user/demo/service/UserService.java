package com.example.user.demo.service;

import com.example.user.demo.entities.UserEntitie;
import com.example.user.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserEntitie> listarTodos() {
        return userRepository.findAll();
    }

    public UserEntitie salvar(UserEntitie usuario) {
        return userRepository.save(usuario);
    }
}
