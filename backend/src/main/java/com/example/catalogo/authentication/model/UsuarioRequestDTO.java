package com.example.catalogo.authentication.model;

public record UsuarioRequestDTO(String nome, UserRoles userRoles, String login, String senha) {
}
