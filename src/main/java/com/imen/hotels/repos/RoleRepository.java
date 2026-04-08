package com.imen.hotels.repos;
import org.springframework.data.jpa.repository.JpaRepository;

import com.imen.hotels.entities.Role;
public interface RoleRepository extends JpaRepository<Role, Long> {
// Spring génère auto : SELECT * FROM role WHERE role = ?
Role findByRole(String role);
}