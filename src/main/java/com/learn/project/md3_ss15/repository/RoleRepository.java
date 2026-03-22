package com.learn.project.md3_ss15.repository;

import com.learn.project.md3_ss15.model.entity.Role;
import com.learn.project.md3_ss15.model.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(RoleName roleName);
}
