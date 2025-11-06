package com.burgeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.burgeur.model.Items;

public interface ItemsRepository extends JpaRepository<Items, Integer>{
	@Query("SELECT COUNT(i) FROM Items i")
	int findCountItem();
}
