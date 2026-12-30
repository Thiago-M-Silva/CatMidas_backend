package com.example.catalogo.storage.media;

import com.example.catalogo.media.person.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Long> {

    List<Person> findByNameContainingIgnoreCase(String name);

    Optional<Person> findFirstByNameIgnoreCase(String name);
}
