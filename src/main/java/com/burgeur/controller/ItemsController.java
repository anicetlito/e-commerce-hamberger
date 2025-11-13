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

import com.burgeur.DtoServiceId.ItemsDtoId;
import com.burgeur.DtoServiceName.ItemsServiceName;
import com.burgeur.ServiceItems.ItemsService;

@RestController
@RequestMapping("/items")
public class ItemsController {
	
	@Autowired
	private ItemsService itemsService;
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_CREATE')")
	@PostMapping("/save")
	private ResponseEntity<String> createItems(@RequestBody ItemsDtoId itemsDto){
		ItemsDtoId saveItem = itemsService.createIteme(itemsDto);
		return new ResponseEntity<>("Items "+saveItem.name()+" bien crée",HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
	@GetMapping("/read")
	public List<ItemsServiceName> read(){
		return itemsService.lire();
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
	@GetMapping("/readId/{id}")
	private ResponseEntity<ItemsServiceName> readId(@PathVariable int id){
		Optional<ItemsServiceName> salectItem = itemsService.lireId(id);
		return salectItem.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
	@GetMapping("/count-items")
	public Integer getCountPrix() {
		return itemsService.getTotalItems();
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_UPDATE')")
	@PutMapping("/update/{id}")
	private ResponseEntity<ItemsDtoId> updateItem(@PathVariable int id, @RequestBody ItemsDtoId itemsDto){
		try{
			ItemsDtoId update = itemsService.modifier(id, itemsDto);
			return ResponseEntity.ok(update);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e){
			return ResponseEntity.noContent().build();
		}
	}
	
	@PreAuthorize("hasAuthority('ADMINISTRATEUR_DELETE')")
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> supprimerItems(@PathVariable int id){
		try {
			String resultat = itemsService.supprimer(id);
			return ResponseEntity.ok(resultat);
		}catch(RuntimeException e) {
			return ResponseEntity.notFound().build();
		}catch(Exception e){
			return ResponseEntity.noContent().build();
		}
	}

}
