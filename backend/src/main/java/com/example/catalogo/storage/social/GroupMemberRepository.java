package com.example.catalogo.storage.social;

import com.example.catalogo.social.group.GroupMember;
import com.example.catalogo.social.group.GroupMemberId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroupMemberRepository extends JpaRepository<GroupMember, GroupMemberId> {

    List<GroupMember> findByIdGroupId(Long groupId);

    List<GroupMember> findByIdUserId(Long userId);
}
