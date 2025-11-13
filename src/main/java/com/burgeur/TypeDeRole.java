package com.burgeur;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

public enum TypeDeRole {
	
	
	UTILISATEUR(Set.of(
			TypePermission.UTILISATEUR_CREATE,
			TypePermission.UTILISATEUR_READ,
			TypePermission.UTILISATEUR_DELETE,
			TypePermission.UTILISATEUR_UPDATE
	)),
	
	
	ADMINISTRATEUR(Set.of(
			
			TypePermission.UTILISATEUR_CREATE,
			TypePermission.UTILISATEUR_READ,
			TypePermission.UTILISATEUR_DELETE,
			TypePermission.UTILISATEUR_UPDATE,
			
			TypePermission.ADMINISTRATEUR_CREATE,
			TypePermission.ADMINISTRATEUR_READ,
			TypePermission.ADMINISTRATEUR_DELETE,
			TypePermission.ADMINISTRATEUR_UPDATE
	));

	
	private final Set<TypePermission> permission;
	
	private TypeDeRole(Set<TypePermission> permission) {
		this.permission = permission;
	}
	
	public Set<TypePermission> getPermission() {
		return permission;
	}

	public Collection<? extends GrantedAuthority> getAuthorities() {
		final List<SimpleGrantedAuthority> grantedAuthority = this.getPermission().stream().map(
				permission -> new SimpleGrantedAuthority(permission.name())
		).collect(Collectors.toList());
		
		grantedAuthority.add(new SimpleGrantedAuthority("ROLE_"+this.name()));
		return grantedAuthority;
	}
}
