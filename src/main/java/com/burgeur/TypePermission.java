package com.burgeur;

public enum TypePermission {
	
	ADMINISTRATEUR_CREATE("administrateur:create"),
	ADMINISTRATEUR_READ("administrateur:read"),
	ADMINISTRATEUR_UPDATE("administrateur:update"),
	ADMINISTRATEUR_DELETE("administrateur:delete"),
	
	UTILISATEUR_CREATE("utilisateur:create"),
	UTILISATEUR_READ("utilisateur:read"),
	UTILISATEUR_UPDATE("utilisateur:update"),
	UTILISATEUR_DELETE("utilisateur:delete");
	
	private final String libelle;

	private TypePermission(String libelle) {
		this.libelle = libelle;
	}

	public String getLibelle() {
		return libelle;
	}

}
