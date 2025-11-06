package com.burgeur.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.burgeur.DtoServiceCount.CommandeCountDto;
import com.burgeur.DtoServiceId.CommandeDtoId;
import com.burgeur.DtoServiceName.CommandeServiceName;
import com.burgeur.ServiceCommande.CommandeService;

@RestController
@RequestMapping("/commande")
public class CommandeController {
	
	@Autowired
	private CommandeService commandeService;
	
	@PostMapping("/save")
	private ResponseEntity<String> createUser(@RequestBody CommandeDtoId commandeDto){
		CommandeDtoId commande = commandeService.createCommande(commandeDto);
		return new ResponseEntity<>("Commmande à "+commande.lieuCom()+" bien crée",HttpStatus.CREATED);
	}
	
	@GetMapping("/read")
	public List<CommandeServiceName> readCommande(){
		return commandeService.lire();
	}
	
	@GetMapping("/readId/{id}")
	public ResponseEntity<CommandeServiceName> readId(@PathVariable int id){
		Optional<CommandeServiceName> selecteCommande = commandeService.lireId(id);
		return selecteCommande.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
		
	}
	
	@GetMapping("/readCount")
	public CommandeCountDto readCount(@RequestParam String valid){
		return commandeService.rechercheCommande(valid);
	}
	
	@GetMapping("/readMontant")
	public Integer getSumCommande() {
		return commandeService.montantCumul();
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<CommandeDtoId> updateCom(@PathVariable int id, @RequestBody CommandeDtoId commandeDtoId){
		try {
			CommandeDtoId updateC = commandeService.modifier(id, commandeDtoId);
			return ResponseEntity.ok(updateC);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.noContent().build();
		}
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteCom(@PathVariable int id){
		try {
			String resultat = commandeService.supprimer(id);
			return ResponseEntity.ok(resultat);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.noContent().build();
		}
	}
	
	// DOCS: implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.3.0'

}
