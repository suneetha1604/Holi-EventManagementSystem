package com.tcs.users.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcs.users.dto.request.LoginRequestDTO;
import com.tcs.users.dto.request.RegisterRequestDTO;
import com.tcs.users.dto.response.AuthResponseDTO;
import com.tcs.users.dto.response.RegisterResponseDTO;
import com.tcs.users.entities.UserEntity;
import com.tcs.users.enums.Role;
import com.tcs.users.exceptions.BusinessException;
import com.tcs.users.repository.UserRepository;
import com.tcs.users.security.JwtUtil;
import com.tcs.users.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository repo,
                           PasswordEncoder encoder,
                           JwtUtil jwtUtil) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }
	@Override
	public RegisterResponseDTO register(RegisterRequestDTO dto) {
		if (repo.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Email already registered");
        }

        UserEntity user = new UserEntity();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setRole(Role.USER);

        repo.save(user);

        return new RegisterResponseDTO("User registered successfully");
	}

	@Override
	public AuthResponseDTO login(LoginRequestDTO dto) {
		UserEntity user = repo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new BusinessException("Invalid credentials"));

        if (!encoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BusinessException("Invalid credentials");
        }
        
        if (!user.isActive()) {
            throw new BusinessException("Your account is deactivated. Contact admin.");
        }

        String token = jwtUtil.generateToken(user);

        AuthResponseDTO res = new AuthResponseDTO();
        res.setToken(token);
        res.setUserId(user.getId());
        res.setEmail(user.getEmail());
        res.setRole(user.getRole().name());

        return res;
	}

}
