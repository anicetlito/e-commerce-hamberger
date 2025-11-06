package com.burgeur.ServiceItems;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.burgeur.DtoServiceId.ItemsDtoId;
import com.burgeur.DtoServiceName.ItemsServiceName;
import com.burgeur.model.Categorie;
import com.burgeur.model.Items;
import com.burgeur.repository.CategoriesRepository;
import com.burgeur.repository.ItemsRepository;

@Service
public class ItemsServiceImpl implements ItemsService{
	
	@Autowired
	private ItemsRepository itemsRepository;
	
	@Autowired
	private CategoriesRepository categorieRepository;

	@Override
	public ItemsDtoId createIteme(ItemsDtoId itemsDto) {
		Categorie categorie = categorieRepository.findById(itemsDto.idCat())
				.orElseThrow(() -> new RuntimeException("Categorie non trouvé"));
		
		Items items = new Items();
		    items.setName(itemsDto.name());
		    items.setDescription(itemsDto.description());
		    items.setImage(itemsDto.image());
		    items.setPrix(itemsDto.prix());
		    items.setCategorie(categorie);
		
		Items saveItem = itemsRepository.save(items);
		return new ItemsDtoId(
				saveItem.getName(),
				saveItem.getDescription(),
				saveItem.getImage(),
				saveItem.getPrix(),
				categorie.getIdCat()
		);
		    
	}

	@Override
	public List<ItemsServiceName> lire() {
		return itemsRepository.findAll().stream()
				.map(i -> new ItemsServiceName(
						i.getName(),
						i.getDescription(),
						i.getImage(),
						i.getPrix(),
						i.getCategorie() != null ? i.getCategorie().getName():null
				)).collect(Collectors.toList());
	}

	@Override
	public Optional<ItemsServiceName> lireId(int id) {
		return itemsRepository.findById(id)
				.map(i -> new ItemsServiceName(
						i.getName(),
						i.getDescription(),
						i.getImage(),
						i.getPrix(),
						i.getCategorie() != null ? i.getCategorie().getName():null
				));
	}

	@Override
	public ItemsDtoId modifier(int id, ItemsDtoId itemsDtoId) {
		
		Items items = itemsRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Categorie non trouvé"));
		
		       items.setName(itemsDtoId.name());
		       items.setDescription(itemsDtoId.description());
		       items.setImage(itemsDtoId.image());
		       items.setPrix(itemsDtoId.prix());
		       
		       if(itemsDtoId.idCat() != 0) {

		   		Categorie categorie = categorieRepository.findById(itemsDtoId.idCat())
		   				.orElseThrow(() -> new RuntimeException("Categorie non trouvé"));
		   		
		   		  items.setCategorie(categorie);
		       }
		       
		 Items updateItem = itemsRepository.save(items);
		 return new ItemsDtoId(
				 updateItem.getName(),
				 updateItem.getDescription(),
				 updateItem.getImage(),
				 updateItem.getPrix(),
				 updateItem.getCategorie() != null ? updateItem.getCategorie().getIdCat():null
		 );
		
	}

	@Override
	public String supprimer(int id) {
		if(!itemsRepository.existsById(id)) {
			throw new RuntimeException("Items non trouvé"); 
		}
		
		itemsRepository.deleteById(id);
		return "Items supprimé";
	}

	@Override
	public Integer getTotalItems() {
		return itemsRepository.findCountItem();
	}
	
}
