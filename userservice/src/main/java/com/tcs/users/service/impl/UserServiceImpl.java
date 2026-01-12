package com.tcs.users.service.impl;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcs.users.dto.response.UserResponseDTO;
import com.tcs.users.entities.UserEntity;
import com.tcs.users.exceptions.BusinessException;
import com.tcs.users.mappers.UserMapper;
import com.tcs.users.repository.UserRepository;
import com.tcs.users.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder encoder;

    public UserServiceImpl(UserRepository userRepository,
                           UserMapper userMapper,PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.encoder=encoder;
    }
	@Override
	public List<UserResponseDTO> getAllUsers() {
		   return userRepository.findAll()
	                .stream()
	                .map(userMapper::toDTO)
	                .toList();
	}

	@Override
	public UserResponseDTO getUserById(Long id) {
		UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User not found"));
        return userMapper.toDTO(user);
	}
	
	@Override
	public String deactivateUser(Long id) {
		UserEntity user = userRepository.findById(id)
		.orElseThrow(() -> new BusinessException("User not found"));
		user.setActive(false);
		return new String("User Deleted Successfully!!");
	}
	
	@Override
	public String activateUser(Long id) {
		UserEntity user = userRepository.findById(id)
		.orElseThrow(() -> new BusinessException("User not found"));
		user.setActive(true);
		return new String("User Deleted Successfully!!");
	}
	
	@Override
	public String updatePassword(Long id, String password) {
		UserEntity user = userRepository.findById(id)
				.orElseThrow(() -> new BusinessException("User not found"));
		user.setPassword(encoder.encode(password));
		
		return new String("password is updated successfully!!");
	}

}
