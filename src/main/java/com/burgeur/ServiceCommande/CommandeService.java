package com.burgeur.ServiceCommande;

import com.burgeur.DtoServiceCount.CommandeCountDto;
import com.burgeur.DtoServiceId.CommandeDtoId;
import com.burgeur.DtoServiceName.CommandeServiceName;
import java.util.Optional;
import java.util.List;

public interface CommandeService {
	CommandeDtoId createCommande(CommandeDtoId commandeDto);
	List<CommandeServiceName> lire();
	CommandeCountDto rechercheCommande(String valid);
	Integer montantCumul();
	Optional<CommandeServiceName> lireId(int id);
	CommandeDtoId modifier(int id, CommandeDtoId commandeDto);
	String supprimer(int id);
}
