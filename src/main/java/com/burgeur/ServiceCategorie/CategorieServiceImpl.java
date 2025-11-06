package com.burgeur.ServiceCategorie;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.burgeur.DtoServiceId.CategorieDtoId;
import com.burgeur.model.Categorie;
import com.burgeur.repository.CategoriesRepository;

@Service
public class CategorieServiceImpl implements CategorieService{
	
	@Autowired
	private CategoriesRepository categorieRepository;

	@Override
	public CategorieDtoId createCategorie(CategorieDtoId categorieDto) {
		Categorie categorie = new Categorie();
		   categorie.setName(categorieDto.name());
		Categorie saveCategorie = categorieRepository.save(categorie);
		return new  CategorieDtoId(
				saveCategorie.getName()
		);  
	}

	@Override
	public List<CategorieDtoId> lire() {
		return categorieRepository.findAll().stream()
				.map(c -> new CategorieDtoId(
						c.getName()
				)).collect(Collectors.toList());
	}

	@Override
	public Optional<CategorieDtoId> lireId(int id) {
		return categorieRepository.findById(id)
				.map(c -> new CategorieDtoId(
						c.getName()
				));
	}

	@Override
	public CategorieDtoId modifier(int id, CategorieDtoId categorieDtoId) {
		Categorie categorie = categorieRepository.findById(id)
		    .orElseThrow(() -> new RuntimeException("Categorie non trouvé"));
		    categorie.setName(categorieDtoId.name());
		    
	    Categorie saveCategorie = categorieRepository.save(categorie);
	    return new CategorieDtoId(
		  saveCategorie.getName()
	    );
		    
	}

	@Override
	public String supprimer(int id) {
		if(!categorieRepository.existsById(id)) {
			throw new RuntimeException("Categorie non trouvé");
		}
		categorieRepository.deleteById(id);
		return "Categorie supprimé";
	}

}
