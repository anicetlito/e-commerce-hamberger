package com.burgeur.ServiceUtilisateur;

import java.util.List;
import java.util.Optional;
import com.burgeur.DtoServiceId.UtilisateurDtoId;
import com.burgeur.DtoServiceName.UtulisateurServiceName;

public interface UtilisateurService {

	UtilisateurDtoId createUser(UtilisateurDtoId utilisateurDtoId);
	UtilisateurDtoId createAdmin(UtilisateurDtoId utilisateurDtoId);
	List<UtulisateurServiceName> lire();
	Optional<UtulisateurServiceName> lireId(int id);
	Integer sumUtilisateurActif();
	UtilisateurDtoId modifier(int id, UtilisateurDtoId utilisateurDtoId);
	String supprimer(int id);
}
