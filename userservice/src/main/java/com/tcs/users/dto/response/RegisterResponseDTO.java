package com.tcs.users.dto.response;

public class RegisterResponseDTO {
	    private String message;

	    public RegisterResponseDTO() {}

	    public RegisterResponseDTO(String message) {
	        this.message = message;
	    }

	    public String getMessage() {
	        return message;
	    }
}
