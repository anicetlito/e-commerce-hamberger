package com.burgeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.burgeur.model.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Integer>{

}
