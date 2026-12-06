package com.task.taskmanagement.repository;

import com.task.taskmanagement.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Integer> {
    boolean existsByAuthority(String name);
}
