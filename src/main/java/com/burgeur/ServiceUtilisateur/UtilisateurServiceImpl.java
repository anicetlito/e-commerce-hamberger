package com.burgeur.ServiceUtilisateur;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.burgeur.model.Role;
import com.burgeur.model.Utilisateur;
import com.burgeur.TypeDeRole;
import com.burgeur.DtoServiceId.UtilisateurDtoId;
import com.burgeur.DtoServiceName.UtulisateurServiceName;
import com.burgeur.repository.UtilisateurRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UtilisateurServiceImpl implements UtilisateurService, UserDetailsService{
	
	@Autowired
	private UtilisateurRepository utilisateurRepository;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Override
	public UtilisateurDtoId createUser(UtilisateurDtoId utilisateurDtoId) {
		
		if(utilisateurDtoId.email()==null || utilisateurDtoId.email().isEmpty()) {
			throw new RuntimeException("Email Obligatoire");
		}
		
		if(!utilisateurDtoId.email().contains("@") || !utilisateurDtoId.email().contains(".")) {
			throw new RuntimeException("Email invalide");
		}
		
		Optional<Utilisateur> utilisateurOptional = utilisateurRepository.findByEmail(utilisateurDtoId.email());
		if(utilisateurOptional.isPresent()) {
			throw new RuntimeException("Votre adresse email est déja utilisé");
		}
		
		Role roleUtilisateur = new Role();
		roleUtilisateur.setLibelle(TypeDeRole.UTILISATEUR);
		
		Utilisateur utilisateur = new Utilisateur();
		   utilisateur.setName(utilisateurDtoId.name());
		   utilisateur.setEmail(utilisateurDtoId.email());
		   utilisateur.setMdp(passwordEncoder.encode(utilisateurDtoId.mdp()));
		   utilisateur.setPhone(utilisateurDtoId.phone());
		   utilisateur.setRole(roleUtilisateur);
           //utilisateur.setActif(true);
		   
		Utilisateur saveUser = utilisateurRepository.save(utilisateur);
		return new UtilisateurDtoId(
				saveUser.getName(),
				saveUser.getEmail(),
				saveUser.getMdp(),
				saveUser.getPhone()
		);
	}
	
	@Override
	public UtilisateurDtoId createAdmin(UtilisateurDtoId utilisateurDtoId) {
		if(utilisateurDtoId.email()==null || utilisateurDtoId.email().isEmpty()) {
			throw new RuntimeException("Email Obligatoire");
		}
		
		if(!utilisateurDtoId.email().contains("@") || !utilisateurDtoId.email().contains(".")) {
			throw new RuntimeException("Email invalide");
		}
		
		Optional<Utilisateur> utilisateurOptional = utilisateurRepository.findByEmail(utilisateurDtoId.email());
		if(utilisateurOptional.isPresent()) {
			throw new RuntimeException("Votre adresse email est déja utilisé");
		}
		
		Role roleUtilisateur = new Role();
		roleUtilisateur.setLibelle(TypeDeRole.ADMINISTRATEUR);
		
		Utilisateur utilisateur = new Utilisateur();
		   utilisateur.setName(utilisateurDtoId.name());
		   utilisateur.setEmail(utilisateurDtoId.email());
		   utilisateur.setMdp(passwordEncoder.encode(utilisateurDtoId.mdp()));
		   utilisateur.setPhone(utilisateurDtoId.phone());
		   utilisateur.setRole(roleUtilisateur);
           //utilisateur.setActif(true);
		   
		Utilisateur saveUser = utilisateurRepository.save(utilisateur);
		return new UtilisateurDtoId(
				saveUser.getName(),
				saveUser.getEmail(),
				saveUser.getMdp(),
				saveUser.getPhone()
		);
	}

	@Override
	public List<UtulisateurServiceName> lire() {
		return utilisateurRepository.findAll().stream()
				.map(u -> new UtulisateurServiceName(
						u.getName(),
						u.getEmail(),
						u.getMdp(),
						u.getPhone(),
						u.getRole() != null ? u.getRole().getLibelle():null
						
				)).collect(Collectors.toList());
	}

	@Override
	public Optional<UtulisateurServiceName> lireId(int id) {
		return utilisateurRepository.findById(id)
				.map(u -> new UtulisateurServiceName(
						u.getName(), 
						u.getEmail(), 
						u.getMdp(), 
						u.getPhone(),
						u.getRole() != null ? u.getRole().getLibelle():null));
	}

	@Override
	public UtilisateurDtoId modifier(int id, UtilisateurDtoId utilisateurDtoId) {
		Utilisateur utilisateur = utilisateurRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
		
		     utilisateur.setName(utilisateurDtoId.name());
		     utilisateur.setEmail(utilisateurDtoId.email());
		     utilisateur.setMdp(passwordEncoder.encode(utilisateurDtoId.mdp()));
		     utilisateur.setPhone(utilisateurDtoId.phone());
		     
		 Utilisateur saveUser = utilisateurRepository.save(utilisateur);
		 return new UtilisateurDtoId(
				 saveUser.getName(),
				 saveUser.getEmail(),
				 saveUser.getMdp(),
				 saveUser.getPhone()
		 );
	}

	@Override
	public String supprimer(int id) {
		if(!utilisateurRepository.existsById(id)) {
			throw new RuntimeException("Utilisateur non trouvé");
		}
		
		utilisateurRepository.deleteById(id);
		return "Utilisateur supprimé";
	}


	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		// Chercher par email
	    Optional<Utilisateur> utilisateurParEmail = utilisateurRepository.findByEmail(username);
	    if(utilisateurParEmail.isPresent()) {
	        return utilisateurParEmail.get();
	    }
	    
	    // Si pas trouvé par email, chercher par nom
	    Optional<Utilisateur> utilisateurParNom = utilisateurRepository.findByName(username);
	    if(utilisateurParNom.isPresent()) {
	        return utilisateurParNom.get();
	    }
	    
	    throw new UsernameNotFoundException("Aucun Utilisateur ne correspond à cet identifiant");

	 }

	@Override
	public Integer sumUtilisateurActif() {
		return utilisateurRepository.sumUtilisateur();
	}

}
