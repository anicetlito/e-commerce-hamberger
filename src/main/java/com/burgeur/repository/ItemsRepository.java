package com.burgeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.burgeur.model.Items;

public interface ItemsRepository extends JpaRepository<Items, Integer>{

}
