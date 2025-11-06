package com.burgeur.ConfigurationSecurity;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.burgeur.ServiceUtilisateur.UtilisateurServiceImpl;
import com.burgeur.model.Utilisateur;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	private final String ENCRIPTION_KEY = "608f36e92dc66d97d5933f0e6371493cb4fc05b1aa8f8de64014732472303a7c";
    private final String BEARER = "bearer";
	
	@Autowired
	private UtilisateurServiceImpl utilisateurService;
	
	public Map<String,String> generate (String username){
		Utilisateur utilisateur = (Utilisateur) this.utilisateurService.loadUserByUsername(username);
		return this.generateWt(utilisateur);
	}
	
	private Map<String,String> generateWt(Utilisateur utilisateur){
		final long currentTime = System.currentTimeMillis();
		final long ExpirationTime = currentTime + 60 * 60 * 1000;
		
		final Map<String, Object> claims = Map.of(
				"nom", utilisateur.getName(),
				Claims.EXPIRATION, new Date(ExpirationTime), 
				Claims.SUBJECT, utilisateur.getEmail()
		);
		
		final String bearer = Jwts.builder()
				
				.setIssuedAt(new Date(currentTime))
				.setExpiration(new Date(currentTime))
			    .setSubject(utilisateur.getEmail())
			    .setClaims(claims)
			    .signWith(getKey(), SignatureAlgorithm.HS256)
			    .compact();
		return Map.of(BEARER, bearer);
			    
	}
	
	private Key getKey() {
		final byte[] decoder = Decoders.BASE64.decode(ENCRIPTION_KEY);
		return Keys.hmacShaKeyFor(decoder);
	}
	
	public String axtranctUsername(String token) {
		return this.getClaim(token, Claims::getSubject);

	}

	public boolean isTokenExpired(String token) {
		Date expirationDate = this.getClaim(token, Claims::getExpiration);
		return expirationDate.before(new Date()); 
	}

	private <T> T getClaim(String token, Function<Claims, T> function){
		Claims claims = getAllClaims(token);
		return function.apply(claims); 
	}
	
	private Claims getAllClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(this.getKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
	}


}
