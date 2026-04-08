package com.imen.hotels.security;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.imen.hotels.entities.User;
import com.imen.hotels.service.UserService;
// @Service → Spring détecte AUTOMATIQUEMENT cette classe comme implémentation
// de UserDetailsService. Pas besoin de la déclarer dans SecurityConfig !
@Service
public class MyUserDetailsService implements UserDetailsService {
@Autowired
UserService userService;
// Spring Security appelle cette méthode à CHAQUE tentative de login
// username = ce que l'utilisateur a saisi dans le formulaire
@Override
public UserDetails loadUserByUsername(String username)
throws UsernameNotFoundException {
// 1. Cherche l'utilisateur dans la base via notre service JPA
User user = userService.findUserByUsername(username);
// 2. Si introuvable → Spring affiche le message d'erreur sur login.html
if (user == null)
throw new UsernameNotFoundException(
"Utilisateur introuvable : " + username
);
// 3. Convertit notre liste de Role en liste de GrantedAuthority
// (le type que Spring Security comprend pour les rôles)
List<GrantedAuthority> authorities = new ArrayList<>();
user.getRoles().forEach(role ->
// SimpleGrantedAuthority prend juste le nom du rôle en String
authorities.add(
new SimpleGrantedAuthority(role.getRole())
)
);
// 4. Retourne un UserDetails Spring Security (PAS notre entité User !)
// Spring compare automatiquement le mot de passe saisi avec le hash BCrypt
return new org.springframework.security.core.userdetails.User(
user.getUsername(),
user.getPassword(), // hash BCrypt depuis la base
authorities
);
}
}