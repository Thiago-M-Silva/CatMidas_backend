package com.example.catalogo.authentication.model;

public record UsuarioResponseDTO(Long id, String Nome, UserRoles userRoles, String login, String senha) {
    public UsuarioResponseDTO(Usuario usuario){
        this(usuario.getId(),
                usuario.getNome(),
                usuario.getRole(),
                usuario.getLogin(),
                usuario.getSenha());
    }
}
