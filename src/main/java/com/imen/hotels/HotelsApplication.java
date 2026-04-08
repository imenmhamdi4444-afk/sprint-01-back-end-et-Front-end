package com.imen.hotels;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.imen.hotels.service.HotelService;
import com.imen.hotels.service.UserService;





@SpringBootApplication
public class HotelsApplication implements CommandLineRunner {
	
	@Autowired
	private HotelService hotelService;
	
	@Autowired
	private UserService userService;  // Injection du service utilisateur
	 //convertion auto
	@Bean
	public ModelMapper modelMapper() {
	// Une seule instance de ModelMapper partagée dans toute l'application
	return new ModelMapper();
	}
	// ============================================================
	// Initialisation des utilisateurs et rôles
	// ============================================================
	// @PostConstruct : cette méthode est appelée UNE SEULE FOIS après que
	// Spring a créé et injecté tous les beans de HotelsApplication
	// C'est l'endroit idéal pour insérer des données initiales.
	// ============================================================
	
	// ⚠️ COMMENTÉ APRÈS PREMIER DÉMARRAGE RÉUSSI ⚠️
	/*
	@PostConstruct
	void init_users() {
		
		// IMPORTANT : commente ce bloc après le PREMIER démarrage réussi !
		// Sinon à chaque redémarrage les users seront supprimés et recréés.
		
		// Supprime d'abord les anciennes données (pour éviter les doublons)
		userService.deleteAllUsers();
		userService.deleteAllRoles();
		
		// Note : deleteAllUsers() supprime d'abord les entrées de user_role
		// grâce à CascadeType.ALL sur la relation @ManyToMany
		
		// Crée les rôles (null pour l'ID = auto-incrément)
		userService.addRole(new Role(null, "ADMIN"));
		userService.addRole(new Role(null, "AGENT"));
		userService.addRole(new Role(null, "USER"));
		
		// Crée les utilisateurs (le mot de passe sera haché par saveUser())
		userService.saveUser(new User(null, "admin", "123", true, null));
		userService.saveUser(new User(null, "agent", "123", true, null));
		userService.saveUser(new User(null, "user1", "123", true, null));
		
		// Assigne les rôles
		userService.addRoleToUser("admin", "ADMIN");
		userService.addRoleToUser("agent", "AGENT");
		userService.addRoleToUser("agent", "USER");
		userService.addRoleToUser("user1", "USER");
	}
	*/
	
	@Override
	public void run(String... args) throws Exception {
		// Ton code existant pour les hôtels...
		if (hotelService.getAllHotels().isEmpty()) {
			System.out.println("=== CRÉATION DES HÔTELS DE DÉMONSTRATION ===");
			// Création des hôtels de démonstration...
		}
	}

	public static void main(String[] args) {
		SpringApplication.run(HotelsApplication.class, args);
	}
}