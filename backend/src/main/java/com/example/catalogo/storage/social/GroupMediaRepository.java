package com.example.catalogo.storage.social;

import com.example.catalogo.social.group.GroupMedia;
import com.example.catalogo.social.group.GroupMediaId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroupMediaRepository extends JpaRepository<GroupMedia, GroupMediaId> {

    List<GroupMedia> findByIdGroupId(Long groupId);

    List<GroupMedia> findByIdMediaItemId(Long mediaItemId);
}
