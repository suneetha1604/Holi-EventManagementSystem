package com.tcs.users.service;

import com.tcs.users.dto.request.LoginRequestDTO;
import com.tcs.users.dto.request.RegisterRequestDTO;
import com.tcs.users.dto.response.AuthResponseDTO;
import com.tcs.users.dto.response.RegisterResponseDTO;

public interface AuthService {
	RegisterResponseDTO register(RegisterRequestDTO dto);

	AuthResponseDTO login(LoginRequestDTO dto);
}
