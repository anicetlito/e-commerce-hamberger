package com.burgeur.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="commande")
public class Commande {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private int idCom;
	private LocalDate dateCom;
	private LocalTime heureCom;
	private int qte;
	private String lieuCom;
	private int totale;
	private String valid;
	
	@ManyToOne
	@JoinColumn(name="idItem")
	private Items items;
	
	@ManyToOne
	@JoinColumn(name="idUser")
	private Utilisateur utilisateur;

	public int getIdCom() {
		return idCom;
	}

	public void setIdCom(int idCom) {
		this.idCom = idCom;
	}

	public LocalDate getDateCom() {
		return dateCom;
	}

	public void setDateCom(LocalDate dateCom) {
		this.dateCom = dateCom;
	}

	public LocalTime getHeureCom() {
		return heureCom;
	}

	public void setHeureCom(LocalTime heureCom) {
		this.heureCom = heureCom;
	}

	public int getQte() {
		return qte;
	}

	public void setQte(int qte) {
		this.qte = qte;
	}

	public String getLieuCom() {
		return lieuCom;
	}

	public void setLieuCom(String lieuCom) {
		this.lieuCom = lieuCom;
	}

	public int getTotale() {
		return totale;
	}

	public void setTotale(int totale) {
		this.totale = totale;
	}

	public String getValid() {
		return valid;
	}

	public void setValid(String valid) {
		this.valid = valid;
	}

	public Items getItems() {
		return items;
	}

	public void setItems(Items items) {
		this.items = items;
	}

	public Utilisateur getUtilisateur() {
		return utilisateur;
	}

	public void setUtilisateur(Utilisateur utilisateur) {
		this.utilisateur = utilisateur;
	}
	

}
