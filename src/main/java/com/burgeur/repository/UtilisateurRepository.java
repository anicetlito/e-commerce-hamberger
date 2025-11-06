package com.burgeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import com.burgeur.model.Utilisateur;



public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer>{
	Optional<Utilisateur> findByEmail(String email); // Pour Athentification email
    Optional<Utilisateur> findByName(String nom); // Pour Athentification name
    @Query("SELECT COUNT(u) FROM Utilisateur u")
    int sumUtilisateur();

}
