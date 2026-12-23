package com.example.catalogo.storage.social;

import com.example.catalogo.social.group.Group;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroupRepository extends JpaRepository<Group, Long> {

    List<Group> findByKind(String kind);

    List<Group> findByNameContainingIgnoreCase(String name);
}
