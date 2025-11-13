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

import com.burgeur.DtoServiceId.CategorieDtoId;
import com.burgeur.ServiceCategorie.CategorieService;

@RestController
@RequestMapping("/categorie")
public class CategoriesController {
	
	@Autowired
	private CategorieService categorieService;
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_CREATE')")
	@PostMapping("/save")
	public ResponseEntity<String> createCategorie(@RequestBody CategorieDtoId categorieDto){
		CategorieDtoId create = categorieService.createCategorie(categorieDto);
		return new ResponseEntity<>("Categorie "+create.name()+" crée avec sucées",HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
	@GetMapping("/read")
	public List<CategorieDtoId> reade(){
		return categorieService.lire();
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
	@GetMapping("/readId/{id}")
	public ResponseEntity<CategorieDtoId> readId(@PathVariable int id){
		Optional<CategorieDtoId> lireId = categorieService.lireId(id);
		return lireId.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_UPDATE')")
	@PutMapping("/update/{id}")
	public ResponseEntity<CategorieDtoId> update(@PathVariable int id, @RequestBody CategorieDtoId categorieDto){
		try {
			CategorieDtoId updateCategorie = categorieService.modifier(id, categorieDto);
			return ResponseEntity.ok(updateCategorie);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.noContent().build();
		}
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_DELETE')")
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable int id){
		try{
			String resultat = categorieService.supprimer(id);
			return ResponseEntity.ok(resultat);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e) {
			return ResponseEntity.noContent().build();
		}
		
	}
	
}
