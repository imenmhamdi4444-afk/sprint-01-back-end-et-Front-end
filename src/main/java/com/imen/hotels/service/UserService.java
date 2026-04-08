package com.imen.hotels.service;
import com.imen.hotels.entities.Role;
import com.imen.hotels.entities.User;
public interface UserService {
void deleteAllUsers(); // efface tous les users
void deleteAllRoles(); // efface tous les rôles
User saveUser(User user); // encode mdp + sauvegarde
User findUserByUsername(String username); // cherche par username
Role addRole(Role role); // crée un rôle
User addRoleToUser(String username, String role); // assigne un rôle à un user
}