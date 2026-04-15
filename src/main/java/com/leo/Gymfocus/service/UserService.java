package com.leo.Gymfocus.service;

import com.leo.Gymfocus.dto.UserRequestDTO;
import com.leo.Gymfocus.model.UserModel;
import com.leo.Gymfocus.repository.UserRepository;
import com.leo.Gymfocus.security.JWTService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;
    private final JWTService jwtService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repository, JWTService jwtService) {
        this.repository = repository;
        this.jwtService = jwtService;
    }

    // CADASTRO
    public UserModel cadastrar(UserRequestDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email já cadastrado");
        }

        UserModel user = new UserModel();
        user.setEmail(dto.getEmail());
        user.setNome(dto.getNome());
        user.setSenha(encoder.encode(dto.getSenha()));

        return repository.save(user);
    }

    // LOGIN → AGORA RETORNA TOKEN
    public String login(UserRequestDTO dto) {
        UserModel user = repository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!encoder.matches(dto.getSenha(), user.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        return jwtService.gerarToken(user.getEmail(), user.getNome()); // ← passa o nome
    }
}