package com.example.catalogo.storage.social;

import com.example.catalogo.social.group.GroupPerson;
import com.example.catalogo.social.group.GroupPersonId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroupPersonRepository extends JpaRepository<GroupPerson, GroupPersonId> {

    List<GroupPerson> findByIdGroupId(Long groupId);

    List<GroupPerson> findByIdPersonId(Long personId);
}
