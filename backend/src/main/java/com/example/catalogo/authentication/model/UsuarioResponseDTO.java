package com.example.catalogo.authentication.model;

public record UsuarioResponseDTO(Long id, String nome, UserRoles userRoles, String login) {
    public UsuarioResponseDTO(User user) {
        this(
                user.getId(),
                user.getPublicUsername(),
                user.getRole(),
                user.getEmail()
        );
    }
}
