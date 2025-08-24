package com.demo.security;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.dto.LoginRequestDTO;
import com.demo.dto.LoginResponseDTO;
import com.demo.dto.SignUpResponseDTO;
import com.demo.entity.User;
import com.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final AuthenticationManager authenticationManager;
	private final AuthUtil authUtil;
	private final UserRepository repository;
	private final PasswordEncoder passwordEncoder;

	public LoginResponseDTO login(LoginRequestDTO request) {
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

		User user = (User) authentication.getPrincipal();
		String token = authUtil.generateAccessToken(user);
		return new LoginResponseDTO(token, user.getId());
	}

	public SignUpResponseDTO signup(LoginRequestDTO request) {
		User user = repository.findByUsername(request.getUsername()).orElse(null);
		if (user != null)
			throw new IllegalArgumentException("User already present with the username ::" + request.getUsername());

		user = User.builder()
				.username(request.getUsername())
				.password(passwordEncoder.encode(request.getPassword()))
				.build();
		repository.save(user);

		return new SignUpResponseDTO(user.getId(), user.getUsername());
	}

}
