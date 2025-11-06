package com.burgeur.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="items")
public class Items {
	
	@Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	
    private Integer idItm;
	private String name;
	private String description;
	private int prix;
	private String image;
	
	@OneToMany(mappedBy="items")
	private List<Commande> commande;
	
	@ManyToOne
	@JoinColumn(name="categorie")
	private Categorie categorie;

	public Integer getIdItm() {
		return idItm;
	}

	public void setIdItm(Integer idItm) {
		this.idItm = idItm;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getPrix() {
		return prix;
	}

	public void setPrix(int prix) {
		this.prix = prix;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public Categorie getCategorie() {
		return categorie;
	}

	public void setCategorie(Categorie categorie) {
		this.categorie = categorie;
	}

	public List<Commande> getCommande() {
		return commande;
	}

	public void setCommande(List<Commande> commande) {
		this.commande = commande;
	}
	

}
