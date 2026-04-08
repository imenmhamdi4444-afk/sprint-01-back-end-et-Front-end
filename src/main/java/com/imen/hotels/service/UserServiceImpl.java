package com.imen.hotels.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.imen.hotels.entities.Role;
import com.imen.hotels.entities.User;
import com.imen.hotels.repos.RoleRepository;
import com.imen.hotels.repos.UserRepository;
// @Transactional → si une opération échoue, toute la transaction est annulée.
// Important pour addRoleToUser : si ça échoue, l'user n'est pas modifié à moitié.
@Transactional
@Service
public class UserServiceImpl implements UserService {
@Autowired
UserRepository userRep;
@Autowired
RoleRepository roleRep;
// BCryptPasswordEncoder est injecté depuis SecurityConfig (voir étape 14)
@Autowired
BCryptPasswordEncoder bCryptPasswordEncoder;
@Override
public User saveUser(User user) {
// TOUJOURS hacher le mot de passe avant de sauvegarder !
// Sans ça → mot de passe stocké EN CLAIR = grave faille de sécurité
user.setPassword(
bCryptPasswordEncoder.encode(user.getPassword())
);
return userRep.save(user);
}
@Override
public User addRoleToUser(String username, String rolename) {
User usr = userRep.findByUsername(username);
Role r = roleRep.findByRole(rolename);
// Grace à @Transactional, JPA détecte ce changement et insère
// automatiquement la ligne dans la table user_role
usr.getRoles().add(r);
return usr;
}
@Override
public void deleteAllUsers() { userRep.deleteAll(); }
@Override
public void deleteAllRoles() { roleRep.deleteAll(); }
@Override
public Role addRole(Role role) { return roleRep.save(role); }
@Override
public User findUserByUsername(String username) {
return userRep.findByUsername(username);
}
}