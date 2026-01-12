package com.tcs.users.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.users.dto.response.UserResponseDTO;
import com.tcs.users.exceptions.BusinessException;
import com.tcs.users.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserRestController {
	private final UserService userService;

    public UserRestController(UserService userService) {
        this.userService = userService;
    }
    
    @GetMapping("/admin/all")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers(
            @RequestHeader("X-User-Role") String role) {

        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new BusinessException("Admin access only");
        }

        return ResponseEntity.ok(userService.getAllUsers());
    }
    
    @GetMapping("/admin/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(
            @PathVariable Long id,
            @RequestHeader("X-User-Role") String role) {

        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new BusinessException("Admin access only");
        }

        return ResponseEntity.ok(userService.getUserById(id));
    }
    
    @GetMapping
    public ResponseEntity<UserResponseDTO> getUserDetailsById(
    		@RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Role") String role) {

        if (!"USER".equalsIgnoreCase(role)) {
            throw new BusinessException("USer role required");
        }

        return ResponseEntity.ok(userService.getUserById(userId));
    }
    
    @PatchMapping("/deactivate")
    public ResponseEntity<String> deactivateByUser(
    		@RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Role") String role){
    	
    	if (!"USER".equalsIgnoreCase(role)) {
            throw new BusinessException("USer role required");
        }

    	return ResponseEntity.ok(userService.deactivateUser(userId));
    }
    
    
    @PatchMapping("/activate")
    public ResponseEntity<String> activateByUser(
    		@RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Role") String role){
    	
    	if (!"USER".equalsIgnoreCase(role)) {
            throw new BusinessException("USer role required");
        }

    	return ResponseEntity.ok(userService.activateUser(userId));
    }
    
    @PatchMapping("/admin/{id}/deactive")
    public ResponseEntity<String> deactivateUser(
    		@RequestHeader("X-User-Role") String role,
    		@PathVariable Long id){
    	
    	if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new BusinessException("USer role required");
        }
    	return ResponseEntity.ok(userService.deactivateUser(id));
    }
    
    @PatchMapping("/admin/{id}/activate")
    public ResponseEntity<String> activateUser(
    		@RequestHeader("X-User-Role") String role,
    		@PathVariable Long id){
    	
    	if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new BusinessException("USer role required");
        }
    	return ResponseEntity.ok(userService.activateUser(id));
    }
    
    @PatchMapping("/updatepassword")
    public ResponseEntity<String> updatePassword(
    		@RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Role") String role,
            @RequestBody String password){
    	if (!"USER".equalsIgnoreCase(role)) {
            throw new BusinessException("User role required");
            
        }
    	return ResponseEntity.ok(userService.updatePassword(userId, password));
    }
    
    
    
    
}
