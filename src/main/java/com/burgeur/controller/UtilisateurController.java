package com.burgeur.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.burgeur.ServiceUtilisateur.UtilisateurService;
import com.burgeur.DtoServiceId.UtilisateurDtoId;
import com.burgeur.DtoServiceName.UtulisateurServiceName;

@RestController
@RequestMapping("/users")
public class UtilisateurController {
	
	@Autowired
	private UtilisateurService utilisateurService;
	
	@PreAuthorize("hasAuthority('UTILISATEUR_CREATE')")
	@PostMapping("/inscription")
	public ResponseEntity<?> createUser(@RequestBody UtilisateurDtoId utilisateurDtoId){
		try {
			UtilisateurDtoId saveUser = utilisateurService.createUser(utilisateurDtoId);
			return new ResponseEntity<>("Utilisateur "+ saveUser.name()+" bien crée",HttpStatus.CREATED);
		}catch(RuntimeException e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}catch(Exception e) {
			return new ResponseEntity<>("Erreur Enterne du Serveur",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
	@GetMapping("/read")
	public List<UtulisateurServiceName> read(){
		return utilisateurService.lire();
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
	@GetMapping("/readId/{id}")
	public ResponseEntity<UtulisateurServiceName> readId(@PathVariable int id){
		Optional<UtulisateurServiceName> selcteUser = utilisateurService.lireId(id);
		return selcteUser.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
				
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
	@GetMapping("/readSumUser")
	public Integer sumUser() {
		return utilisateurService.sumUtilisateurActif();
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_UPDATE')")
	@PutMapping("/update/{id}")
	public ResponseEntity<UtilisateurDtoId> update(@PathVariable int id, @RequestBody UtilisateurDtoId utilisateur){
		try {
			UtilisateurDtoId updateUser = utilisateurService.modifier(id, utilisateur);
			return ResponseEntity.ok(updateUser);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.noContent().build();
		}
		
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_DELETE')")
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteId(@PathVariable int id){
		try {
			String resultat = utilisateurService.supprimer(id);
			return ResponseEntity.ok(resultat);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.noContent().build();
		}
	}

}
