package com.burgeur.ServiceItems;

import com.burgeur.DtoServiceId.ItemsDtoId;
import com.burgeur.DtoServiceName.ItemsServiceName;
import java.util.List;
import java.util.Optional;

public interface ItemsService {
	
	ItemsDtoId createIteme(ItemsDtoId itemsDto);
	List<ItemsServiceName> lire();
	Optional<ItemsServiceName> lireId(int id);
	Integer getTotalItems();
	ItemsDtoId modifier(int id, ItemsDtoId itemsDtoId);
	String supprimer(int id);

}
