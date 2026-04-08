package com.imen.hotels.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ============================================================
    // BEAN D'ENCODAGE DES MOTS DE PASSE
    // ============================================================
    // Un seul bean suffit — on retourne BCryptPasswordEncoder directement
    // pour que UserServiceImpl puisse l'injecter avec @Autowired BCryptPasswordEncoder
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ============================================================
    // RÈGLES DE SÉCURITÉ — QUI PEUT ACCÉDER À QUOI
    // ============================================================
    // MyUserDetailsService.java est détecté automatiquement par @Service
    // Pas besoin de déclarer un bean UserDetailsService ici
    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http)
            throws Exception {
        http
            // CSRF désactivé pour simplifier les tests
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests((requests) -> requests
                // URLs publiques : accessibles sans connexion
                .requestMatchers("/", "/login", "/webjars/**", "/api/**")
                    .permitAll()
                // Ajouter un hôtel : ADMIN ou AGENT seulement
                .requestMatchers("/showCreate", "/saveHotel")
                    .hasAnyAuthority("ADMIN", "AGENT")
                // Modifier ou supprimer : ADMIN seulement
                .requestMatchers("/supprimerHotel", "/modifierHotel",
                                 "/updateHotel")
                    .hasAnyAuthority("ADMIN")
                // Voir la liste : tout utilisateur connecté
                .requestMatchers("/ListeHotels")
                    .hasAnyAuthority("ADMIN", "AGENT", "USER")
                // Toute autre URL → doit être connecté
                .anyRequest().authenticated()
            )

            // Formulaire de login personnalisé
            .formLogin((formLogin) -> formLogin
                .loginPage("/login")               // notre page HTML
                .defaultSuccessUrl("/ListeHotels") // redirection après connexion
                .permitAll()
            )

            // Déconnexion
            .logout((logout) -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout") // message "déconnecté" sur login
                .invalidateHttpSession(true)       // invalide la session HTTP
                .clearAuthentication(true)         // efface l'authentification
                .permitAll()
            )

            // HTTP Basic : utile pour tester avec Postman
            .httpBasic(Customizer.withDefaults())

            // Accès refusé → redirige vers cette page
            .exceptionHandling((exception) ->
                exception.accessDeniedPage("/accessDenied"));

        return http.build();
    }

    // ============================================================
    // MÉTHODE JDBC : COMMENTÉE (Phase B utilise JPA)
    // ============================================================
    /*
    @Bean
    public UserDetailsService userDetailsService() {
        JdbcUserDetailsManager jdbc = new JdbcUserDetailsManager(dataSource);

        // Requête pour chercher un utilisateur par username
        jdbc.setUsersByUsernameQuery(
            "SELECT username, password, enabled " +
            "FROM user WHERE username = ?"
        );

        // Requête pour récupérer les rôles d'un utilisateur
        // Spring Security attend les colonnes : username, authority
        jdbc.setAuthoritiesByUsernameQuery(
            "SELECT u.username, r.role AS authority " +
            "FROM user_role ur, user u, role r " +
            "WHERE u.user_id  = ur.user_id " +
            "AND   ur.role_id = r.role_id  " +
            "AND   u.username = ?"
        );

        return jdbc;
    }
    */

    // ============================================================
    // MÉTHODE IN MEMORY : COMMENTÉE (Phase B utilise JPA)
    // ============================================================
    /*
    @Bean
    public InMemoryUserDetailsManager userDetailsServiceInMemory() {
        BCryptPasswordEncoder encoder = passwordEncoder();

        // ADMIN : peut tout faire
        UserDetails admin = User.withUsername("admin")
            .password(encoder.encode("123"))
            .authorities("ADMIN")
            .build();

        // AGENT : peut voir et ajouter seulement
        UserDetails agent = User.withUsername("agent")
            .password(encoder.encode("123"))
            .authorities("AGENT", "USER")
            .build();

        // USER : lecture seule
        UserDetails user1 = User.withUsername("user1")
            .password(encoder.encode("123"))
            .authorities("USER")
            .build();

        return new InMemoryUserDetailsManager(admin, agent, user1);
    }
    */
}