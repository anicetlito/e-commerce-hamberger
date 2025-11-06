package com.burgeur.ServiceCategorie;

import java.util.List;
import java.util.Optional;
import com.burgeur.DtoServiceId.CategorieDtoId;

public interface CategorieService {
	
	CategorieDtoId createCategorie(CategorieDtoId categorieDto);
	List<CategorieDtoId> lire();
	Optional<CategorieDtoId> lireId(int id);
	CategorieDtoId modifier(int id, CategorieDtoId categorieDtoId);
	String supprimer(int id);

}
