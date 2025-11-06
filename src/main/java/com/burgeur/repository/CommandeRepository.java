package com.burgeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.burgeur.model.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Integer>{
	@Query("SELECT COUNT(c) FROM Commande c WHERE c.valid= :valid")
	Long findByValid(String valid);
	
	@Query("SELECT SUM(c.totale) FROM Commande c")
	int findSumArgent();
}
