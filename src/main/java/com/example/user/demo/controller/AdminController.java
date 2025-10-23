package com.example.user.demo.controller;

import com.example.user.demo.entities.UserEntitie;
import com.example.user.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final UserService userService;

    public AdminController(UserService usuarioService) {
        this.userService = usuarioService;
    }

    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        List<UserEntitie> usuarios = userService.listarTodos();
        model.addAttribute("usuarios", usuarios);
        return "adminlista";
    }

    @GetMapping("/cadastro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new UserEntitie());
        return "cadastro";
    }

    @PostMapping("/cadastro")
    public String cadastrarUsuario(@Valid @ModelAttribute("usuario") UserEntitie usuario, BindingResult result) {
        if (result.hasErrors()) {
            return "cadastro";
        }
        userService.salvar(usuario);
        return "redirect:/admin/usuarios";
    }
}
