package com.example.crud.controller;

import com.example.crud.models.User;
import com.example.crud.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("usuarios", repo.findAll());
        model.addAttribute("nuevoUsuario", new User());
        return "index";
    }

    @PostMapping("/guardar")
    public String guardar(User user) {
        if (user != null) {
            repo.save(user);
        }
        return "redirect:/";
    }
}
