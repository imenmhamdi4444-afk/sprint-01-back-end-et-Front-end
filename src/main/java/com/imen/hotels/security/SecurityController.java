
package com.imen.hotels.security;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class SecurityController {

	// Affiche la page "Accès Refusé"
	// Cette route est appelée automatiquement par Spring quand
	// un utilisateur tente d'accéder à une page sans permission
	@GetMapping("/accessDenied")
	public String accessDenied() {
		return "accessDenied"; // retourne templates/accessDenied.html
	}

	// Affiche la page de login personnalisée
	@GetMapping("/login")
	public String login() {
		return "login"; // retourne templates/login.html
	}

	// Déconnecte l'utilisateur et redirige vers login avec paramètre logout
	// PDF page 8 : méthode logout avec request.logout()
	@GetMapping("/logout")
	public String logout(HttpServletRequest request) throws ServletException {
		request.logout(); // invalide la session Spring Security
		return "redirect:/login?logout"; // ?logout pour afficher le message vert
	}
}