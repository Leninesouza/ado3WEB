package com.example.user.demo.controller;

import com.example.user.demo.entities.UserEntitie;
import com.example.user.demo.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService usuarioService) {
        this.userService = usuarioService;
    }

    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        List<UserEntitie> usuarios = userService.listarTodos();
        model.addAttribute("usuarios", usuarios);
        return "lista";
    }
}
