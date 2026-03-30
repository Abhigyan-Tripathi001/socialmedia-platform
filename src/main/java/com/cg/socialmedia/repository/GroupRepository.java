package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.GroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<GroupEntity, Integer> {
    List<GroupEntity> findByAdminId(int adminId);
}