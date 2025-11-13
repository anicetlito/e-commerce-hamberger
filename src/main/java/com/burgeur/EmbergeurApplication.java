package com.burgeur;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.burgeur.model.Role;
import com.burgeur.model.Utilisateur;
import com.burgeur.repository.UtilisateurRepository;

@SpringBootApplication
public class EmbergeurApplication implements CommandLineRunner{
	
	private final UtilisateurRepository utilisateurRepository;
	private final PasswordEncoder passwordEncoder;
	
	public EmbergeurApplication(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
		this.utilisateurRepository = utilisateurRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public static void main(String[] args) {
		SpringApplication.run(EmbergeurApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Utilisateur admin = new Utilisateur();
		  admin.setActif(true);
		  admin.setName("admin");
		  admin.setMdp(passwordEncoder.encode("harilisyAdmin"));
		  admin.setEmail("harilisyJoel@gmail.com");
		  
		  
	   Role roleAdmin = new Role();
		  roleAdmin.setLibelle(TypeDeRole.ADMINISTRATEUR);
		  admin.setRole(roleAdmin);
		  admin = this.utilisateurRepository.findByEmail("harilisyJoel@gmail.com").orElse(admin);
		  this.utilisateurRepository.save(admin);
		  
		
	}

}
