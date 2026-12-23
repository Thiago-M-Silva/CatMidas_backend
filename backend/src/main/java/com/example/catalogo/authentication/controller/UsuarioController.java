package com.example.catalogo.authentication.controller;

import com.example.catalogo.authentication.model.*;
import com.example.catalogo.authentication.security.TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("usuario")
@Tag(name = "usuario-endpoint")
public class UsuarioController {

    @Autowired
    private UserStore userStore;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @GetMapping
    @Operation(summary = "busca todos os usuarios armazenados", method = "GET")
    public List<UsuarioResponseDTO> getAll() {
        return userStore.findAll().stream().map(UsuarioResponseDTO::new).toList();
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PostMapping
    @Operation(summary = "persiste um novo item no banco de dados", method = "POST")
    public void saveUser(@RequestBody UsuarioRequestDTO data) {
        User userData = new User(data);
        userStore.save(userData);
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @DeleteMapping("/{id}")
    @Operation(summary = "deleta o item selecionado", method = "DELETE")
    public void deleteUser(@PathVariable("id") Long id) {
        userStore.deleteById(id);
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PutMapping("/{id}")
    @Operation(summary = "atualiza o item selecionado", method = "PUT")
    public void updateUsuario(@PathVariable("id") Long id, @RequestBody UsuarioRequestDTO data) {
        User user = new User(data);
        userStore.deleteById(id);
        userStore.save(user);
    }

    @PostMapping("/login")
    @Operation(summary = "endpoint de login de usuario", method = "POST")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid AuthenticationDTO data) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.login(), data.senha());
        var auth = authenticationManager.authenticate(usernamePassword);
        var token = tokenService.generateToken((User) auth.getPrincipal());
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/register")
    @Operation(summary = "endpoint de registro de usuario", method = "POST")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterDTO data) {
        if (userStore.findByEmail(data.login()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        String encryptedPassword = new BCryptPasswordEncoder().encode(data.senha());
        User user = new User(data.nome(), data.login(), encryptedPassword, data.role());

        userStore.save(user);

        return ResponseEntity.ok().build();
    }
}
