package com.burgeur.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.burgeur.DtoServiceId.UtilisateurDtoId;
import com.burgeur.ServiceUtilisateur.UtilisateurService;

@RestController
@RequestMapping("/admin")
public class AdministrateurController {
	
	@Autowired
	private UtilisateurService utilisateurService;
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_CREATE')")
	@PostMapping("/inscription")
	public ResponseEntity<?> createUser(@RequestBody UtilisateurDtoId utilisateurDtoId){
		try {
			UtilisateurDtoId saveAdmin = utilisateurService.createAdmin(utilisateurDtoId);
			return new ResponseEntity<>("Administrateur "+ saveAdmin.name()+" bien crée",HttpStatus.CREATED);
		}catch(RuntimeException e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}catch(Exception e) {
			return new ResponseEntity<>("Erreur Enterne du Serveur",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
