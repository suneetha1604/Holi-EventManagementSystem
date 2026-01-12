package com.tcs.users.service;

import java.util.List;

import com.tcs.users.dto.response.UserResponseDTO;

public interface UserService {

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

	String deactivateUser(Long id);
	String activateUser(Long id);

	String updatePassword(Long id, String password);
    
    
}
