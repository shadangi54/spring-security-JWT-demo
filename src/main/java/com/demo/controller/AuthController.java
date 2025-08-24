package com.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.dto.LoginRequestDTO;
import com.demo.dto.LoginResponseDTO;
import com.demo.dto.SignUpResponseDTO;
import com.demo.security.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request){
		return ResponseEntity.ok(authService.login(request));
	}
	
	@PostMapping("/signup")
	public ResponseEntity<SignUpResponseDTO> signup(@RequestBody LoginRequestDTO request ){
		return ResponseEntity.ok(authService.signup(request));
	}
}
