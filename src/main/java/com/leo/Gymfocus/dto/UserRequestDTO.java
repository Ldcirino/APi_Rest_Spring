package com.leo.Gymfocus.dto;

import lombok.Data;

@Data
public class UserRequestDTO {
    private String email;
    private String senha;
    private String nome;

    // getters e setters
}