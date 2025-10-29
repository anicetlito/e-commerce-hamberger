package com.burgeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.burgeur.model.Categorie;

public interface CategoriesRepository extends JpaRepository<Categorie, Integer>{

}
