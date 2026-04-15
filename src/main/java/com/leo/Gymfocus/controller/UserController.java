package com.leo.Gymfocus.controller;

import com.leo.Gymfocus.dto.UserRequestDTO;
import com.leo.Gymfocus.model.UserModel;
import com.leo.Gymfocus.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public UserModel register(@RequestBody UserRequestDTO dto) {
        return service.cadastrar(dto);
    }

    @PostMapping("/login")
    public String login(@RequestBody UserRequestDTO dto) {
        return service.login(dto);
    }
}