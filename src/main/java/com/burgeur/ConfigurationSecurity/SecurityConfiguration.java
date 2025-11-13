package com.burgeur.ConfigurationSecurity;

import java.util.List;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {
	
	private final BCryptPasswordEncoder bCryptPasswordEncoder;
	private final UserDetailsService userDetailsService;
	private final JwtFilter jwtFilter;
	
	public SecurityConfiguration(BCryptPasswordEncoder bCryptPasswordEncoder, UserDetailsService userDetailsService,
			JwtFilter jwtFilter) {
		this.bCryptPasswordEncoder = bCryptPasswordEncoder;
		this.userDetailsService = userDetailsService;
		this.jwtFilter = jwtFilter;
	}

	@Bean
	 public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        return http
	            .csrf(AbstractHttpConfigurer::disable)
	            .cors(cors -> cors.configurationSource(corsConfigurationSource())) 
	            .authorizeHttpRequests(auth -> auth
	            		
	                .requestMatchers(HttpMethod.POST, "/users/inscription").permitAll()
	                .requestMatchers(HttpMethod.GET, "/users/read").permitAll()
	                .requestMatchers(HttpMethod.GET, "/users/readId/{id}").permitAll()
	                .requestMatchers(HttpMethod.PUT, "/users/update/{id}").permitAll()
	                .requestMatchers(HttpMethod.DELETE, "/users/delete/{id}").permitAll()
	                
	                .requestMatchers(HttpMethod.POST, "/categorie/save").permitAll()
	                .requestMatchers(HttpMethod.GET, "/categorie/read").permitAll()
	                .requestMatchers(HttpMethod.GET, "/categorie/readId/{id}").permitAll()
	                .requestMatchers(HttpMethod.PUT, "/categorie/update/{id}").permitAll()
	                .requestMatchers(HttpMethod.DELETE, "/categorie/delete/{id}").permitAll()
	                
	                
	                .requestMatchers(HttpMethod.POST, "/items/save").permitAll()
	                .requestMatchers(HttpMethod.GET, "/items/read").permitAll()
	                .requestMatchers(HttpMethod.GET, "/items/readId/{id}").permitAll()
	                .requestMatchers(HttpMethod.PUT, "/items/update/{id}").permitAll()
	                .requestMatchers(HttpMethod.DELETE, "/items/delete/{id}").permitAll()
	                
	                .requestMatchers(HttpMethod.POST, "/commande/save").permitAll()
	                .requestMatchers(HttpMethod.GET, "/commande/read").permitAll()
	                .requestMatchers(HttpMethod.GET, "/commande/readId/{id}").permitAll()
	                .requestMatchers(HttpMethod.PUT, "/commande/update/{id}").permitAll()
	                .requestMatchers(HttpMethod.DELETE, "/commande/delete/{id}").permitAll()
	                
	                .requestMatchers(HttpMethod.GET, "/commande/readCount").permitAll()
	                .requestMatchers(HttpMethod.GET, "/items/count-items").permitAll()
	                .requestMatchers(HttpMethod.GET, "/commande/readMontant").permitAll()
	                .requestMatchers(HttpMethod.GET, "/users/readSumUser").permitAll()
	                
	                
	                .requestMatchers(HttpMethod.POST, "/admin/inscription").permitAll()
	                .requestMatchers(HttpMethod.POST, "/authentification/connexion").permitAll()
	                
	                .requestMatchers("/swagger-ui.html", "/swagger-ui/**","/v3/api-docs/**", "/docs/dc-api/**", "/webjars/**", "/swagger-resources/**").permitAll()
	                
	                .requestMatchers("/error").permitAll()
	                .anyRequest().authenticated()
	            )
	            .sessionManagement(httpSessionManagementsConfigurer -> httpSessionManagementsConfigurer
	            .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
	            .build();
	    }
	
	 @Bean
	 public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration configuration = new CorsConfiguration();
	    configuration.setAllowedOriginPatterns(List.of("http://localhost:5173", "http://localhost:3000"));
	    configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	    configuration.setAllowedHeaders(List.of("*"));
	    configuration.setExposedHeaders(List.of("Authorization"));
	    configuration.setMaxAge(3600L);
	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", configuration);
	       return source;
	  }
	
	@Bean
	public AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setUserDetailsService(userDetailsService);
		daoAuthenticationProvider.setPasswordEncoder(bCryptPasswordEncoder);
		return daoAuthenticationProvider;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}
	
	@Bean
	 public OpenAPI springShopOpenAPI() {
	     return new OpenAPI()
	         .info(new Info().title("E-commerce  API")
	             .description("API e-commerce ")
	             .version("v1.0.0")
	             .license(new License().name("Apache 2.0").url("http://springdoc.org")));
	 }

	 @Bean
	 public GroupedOpenApi publicApi() {
	     return GroupedOpenApi.builder()
	         .group("public")
	         .pathsToMatch("/**")
	         .build();
	 }
}
