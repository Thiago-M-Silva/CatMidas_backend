package com.example.catalogo.storage.authentication;

import com.example.catalogo.authentication.model.User;
import com.example.catalogo.authentication.model.UserStore;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
class UserStoreAdapter implements UserStore {

    private final UserRepository userRepository;

    UserStoreAdapter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}
