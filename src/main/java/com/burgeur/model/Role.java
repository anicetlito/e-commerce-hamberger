package com.burgeur.model;

import com.burgeur.TypeDeRole;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="role")
public class Role {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(length=150)
	@Enumerated(EnumType.STRING)
	private TypeDeRole libelle;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public TypeDeRole getLibelle() {
		return libelle;
	}

	public void setLibelle(TypeDeRole libelle) {
		this.libelle = libelle;
	}
	

}
