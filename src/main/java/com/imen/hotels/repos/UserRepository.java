package com.imen.hotels.repos;
import org.springframework.data.jpa.repository.JpaRepository;

import com.imen.hotels.entities.User;
public interface UserRepository extends JpaRepository<User, Long> {
// Spring génère auto : SELECT * FROM user WHERE username = ?
User findByUsername(String username);}