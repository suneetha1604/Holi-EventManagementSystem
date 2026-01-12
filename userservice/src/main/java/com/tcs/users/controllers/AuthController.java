package com.tcs.users.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.users.dto.request.LoginRequestDTO;
import com.tcs.users.dto.request.RegisterRequestDTO;
import com.tcs.users.dto.response.AuthResponseDTO;
import com.tcs.users.dto.response.RegisterResponseDTO;
import com.tcs.users.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService service;

	public AuthController(AuthService service) {
		this.service = service;
	}

	@PostMapping("/register")
	public ResponseEntity<RegisterResponseDTO> register(@Valid @RequestBody RegisterRequestDTO dto) {

		return ResponseEntity.status(HttpStatus.CREATED).body(service.register(dto));
	}
	
	@PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO dto) {

        return ResponseEntity.ok(service.login(dto));
    }
}
