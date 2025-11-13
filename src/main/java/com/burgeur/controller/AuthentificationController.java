package com.burgeur.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.burgeur.ConfigurationSecurity.JwtService;
import com.burgeur.DtoServiceId.AuthentificationDto;

@RestController
@RequestMapping("/authentification")
public class AuthentificationController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtService jwtService;
    
	
	@PostMapping("/connexion")
    public Map<String,String> connexion(@RequestBody AuthentificationDto authentificationDto) {
    	
             final  Authentication authentication = authenticationManager.authenticate(
                 new UsernamePasswordAuthenticationToken(authentificationDto.username(), authentificationDto.password())
             );
             
             if (authentication.isAuthenticated()) {
            	 return  this.jwtService.generate(authentificationDto.username());		 
             }
             return null;
     }

}
