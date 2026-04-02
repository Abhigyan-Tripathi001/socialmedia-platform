package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {

    //  /users/{userId}/groups
    List<Group> findByAdmin_UserID(Integer userId);
}