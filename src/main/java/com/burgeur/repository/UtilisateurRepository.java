package com.burgeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.burgeur.model.Utilisateur;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer>{

}
