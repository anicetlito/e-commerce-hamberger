package com.burgeur.ConfigurationSecurity;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import com.burgeur.ServiceUtilisateur.UtilisateurServiceImpl;
import com.burgeur.model.Utilisateur;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class JwtFilter extends OncePerRequestFilter{
	
	private UtilisateurServiceImpl utilisateurService;
	private JwtService jwtService;
	
	public JwtFilter(UtilisateurServiceImpl utilisateurService, JwtService jwtService) {
		this.utilisateurService = utilisateurService;
		this.jwtService = jwtService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String token = null;
		String username = null;
		boolean isTokenExpired = true;
		
		final String authorisation = request.getHeader("Authorization");
		
		if(authorisation != null && authorisation.startsWith("Bearer")) {
			token = authorisation.substring(7);
			isTokenExpired = jwtService.isTokenExpired(token);
			username = jwtService.axtranctUsername(token);
		}
		
		if(!isTokenExpired && username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			Utilisateur userDetails = (Utilisateur) utilisateurService.loadUserByUsername(username);
			UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
			SecurityContextHolder.getContext().setAuthentication(authenticationToken);
		}
		
		filterChain.doFilter(request, response);	
	}
}
