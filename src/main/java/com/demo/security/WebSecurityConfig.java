package com.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {
	
//	private final PasswordEncoder passwordEncoder;
	private final JWTAuthFilter authFilter;
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
	    httpSecurity
	    .csrf(c -> c.disable())
	    .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	    .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/api/getEmployees", "/auth/**").permitAll()
	            .anyRequest().authenticated())
	    .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);
	    return httpSecurity.build();
	}
	
//	@Bean
//	public UserDetailsService userDetailManager() {
//		UserDetails user1 = User.withUsername("admin")
//				.password(passwordEncoder.encode("admin123"))
//				.roles("ADMIN")
//				.build();
//		
//		UserDetails user2 = User.withUsername("manager")
//				.password(passwordEncoder.encode("manager123"))
//				.roles("MANAGER")
//				.build();
//		
//		return new InMemoryUserDetailsManager(user1, user2);
//	}
//	
}
