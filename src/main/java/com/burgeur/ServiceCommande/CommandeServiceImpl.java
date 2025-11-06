package com.burgeur.ServiceCommande;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.burgeur.DtoServiceCount.CommandeCountDto;
import com.burgeur.DtoServiceId.CommandeDtoId;
import com.burgeur.DtoServiceName.CommandeServiceName;
import com.burgeur.model.Commande;
import com.burgeur.model.Items;
import com.burgeur.model.Utilisateur;
import com.burgeur.repository.CommandeRepository;
import com.burgeur.repository.ItemsRepository;


@Service
public class CommandeServiceImpl implements CommandeService{
	
	@Autowired
	private CommandeRepository commandeRepository;
	
	@Autowired
	private ItemsRepository itemsRepository;

	@Override
	public CommandeDtoId createCommande(CommandeDtoId commandeDto) {
		Utilisateur utilisateur = (Utilisateur)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		Items items = itemsRepository.findById(commandeDto.idItem())
				.orElseThrow(() -> new RuntimeException("Items non trouvé"));
		
		Commande commande = new Commande();
		     commande.setDateCom(commandeDto.dateCom());
		     commande.setHeureCom(commandeDto.heurCom());
		     commande.setLieuCom(commandeDto.lieuCom());
		     commande.setQte(commandeDto.qteCom());
		     commande.setTotale(commandeDto.qteCom() * items.getPrix());
		     commande.setValid(commandeDto.validCom());
		     commande.setItems(items);
		     commande.setUtilisateur(utilisateur);
		     
		Commande saveCommande = commandeRepository.save(commande);
		return new CommandeDtoId(
				saveCommande.getDateCom(),
				saveCommande.getHeureCom(),
				saveCommande.getLieuCom(),
				saveCommande.getQte(),
				saveCommande.getValid(),
				items.getIdItm()
		);

	}

	@Override
	public List<CommandeServiceName> lire() {
		return commandeRepository.findAll().stream()
				.map(co -> new CommandeServiceName(
						co.getDateCom(),
						co.getHeureCom(),
						co.getLieuCom(),
						co.getQte(),
						co.getTotale(),
						co.getValid(),
						co.getItems() != null ? co.getItems().getName():null,
						co.getUtilisateur() != null ? co.getUtilisateur().getPhone():null		
				)).collect(Collectors.toList());
	}

	@Override
	public Optional<CommandeServiceName> lireId(int id) {
		return commandeRepository.findById(id)
				.map(co -> new CommandeServiceName(
						co.getDateCom(),
						co.getHeureCom(),
						co.getLieuCom(),
						co.getQte(),
						co.getTotale(),
						co.getValid(),
						co.getItems() != null ? co.getItems().getName():null,
						co.getUtilisateur() != null ? co.getUtilisateur().getPhone():null
				));
	}

	@Override
	public CommandeDtoId modifier(int id, CommandeDtoId commandeDto) {
		
		Utilisateur utilisateur = (Utilisateur)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		Commande commande = commandeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Commande non trouvé"));
		
		 commande.setDateCom(commandeDto.dateCom());
	     commande.setHeureCom(commandeDto.heurCom());
	     commande.setLieuCom(commandeDto.lieuCom());
	     commande.setQte(commandeDto.qteCom());
	     commande.setValid(commandeDto.validCom());
	     commande.setUtilisateur(utilisateur);
	     
	     if(commandeDto.idItem() != 0) {
	    	 Items items = itemsRepository.findById(commandeDto.idItem())
	 				.orElseThrow(() -> new RuntimeException("Items non trouvé"));
	    	 commande.setItems(items);
	     }
	     
	     Commande saveCommande = commandeRepository.save(commande);
		 return new CommandeDtoId(
				 saveCommande.getDateCom(),
				 saveCommande.getHeureCom(),
				 saveCommande.getLieuCom(),
				 saveCommande.getQte(),
				 saveCommande.getValid(),
				 saveCommande.getItems() != null ? saveCommande.getItems().getIdItm():null
		 );

	}

	@Override
	public String supprimer(int id) {
		if(!commandeRepository.existsById(id)) {
			throw new RuntimeException("Commande non trouvé");
		}
		commandeRepository.deleteById(id);
		return "Commande siprimé";
	}

	@Override
	public CommandeCountDto rechercheCommande(String valid) {
		long count = commandeRepository.findByValid(valid);
		return new CommandeCountDto(count);
	}

	@Override
	public Integer montantCumul() {
		return commandeRepository.findSumArgent();
	}

}
