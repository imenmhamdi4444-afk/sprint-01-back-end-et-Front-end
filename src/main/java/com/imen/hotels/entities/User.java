package com.imen.hotels.entities;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data // Lombok → génère getters, setters, toString, equals
@AllArgsConstructor // Constructeur avec tous les paramètres
@NoArgsConstructor // Constructeur vide (OBLIGATOIRE pour JPA)
@Entity // Cette classe = une table en base de données
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY) // auto-incrément
private Long user_id;
@Column(unique = true) // le username doit être unique dans la table
private String username;
private String password; // sera stocké haché (BCrypt)
private Boolean enabled; // true = compte actif, false = désactivé
// Relation Many-to-Many avec Role
// Un User peut avoir plusieurs Roles, un Role peut appartenir à plusieurs Users
//
// CascadeType.ALL → si on supprime un User, ses entrées dans user_role sont
// aussi supprimées automatiquement
//
// FetchType.EAGER → les rôles sont chargés EN MÊME TEMPS que l'utilisateur
// IMPORTANT : Spring Security a besoin des rôles
// au moment de l'authentification → EAGER obligatoire
// liste vide, pas null
@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
@JoinTable(
 name = "user_role",
 joinColumns = @JoinColumn(name = "user_id"),
 inverseJoinColumns = @JoinColumn(name = "role_id")
)
private List<Role> roles = new ArrayList<>();  // ← new ArrayList() not null !
}