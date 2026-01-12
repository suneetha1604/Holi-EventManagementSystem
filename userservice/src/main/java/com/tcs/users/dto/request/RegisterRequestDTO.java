package com.tcs.users.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequestDTO {
    @NotBlank
    private String fullName;

    @Email
    private String email;

    @Size(min = 6)
    private String password;

	public RegisterRequestDTO() {
		
	}

	public RegisterRequestDTO(@NotBlank String fullName, @Email String email, @Size(min = 6) String password) {
		super();
		this.fullName = fullName;
		this.email = email;
		this.password = password;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "RegisterRequestDTO [fullName=" + fullName + ", email=" + email + ", password=" + password + "]";
	}
    
}
