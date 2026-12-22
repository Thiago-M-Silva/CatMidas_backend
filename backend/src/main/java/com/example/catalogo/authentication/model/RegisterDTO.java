package com.example.catalogo.authentication.model;

public record RegisterDTO(String nome, String login, String senha, UserRoles role) {
}
