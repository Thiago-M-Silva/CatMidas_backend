package com.example.catalogo.authentication.model;

import java.util.List;
import java.util.Optional;

public interface UserStore {

    List<User> findAll();

    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    User save(User user);

    void deleteById(Long id);
}
