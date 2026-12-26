package com.car.car.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class User_login_dto {
	@NotBlank(message = "Please Enter the UserPhone")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Number must be 10 digits, starts with 6-9")
	private String u_phone;
	
	@NotBlank(message = "Please Enter the UserPassword")
	private String u_password;

	public String getU_phone() {
		return u_phone;
	}

	public void setU_phone(String u_phone) {
		this.u_phone = u_phone;
	}

	public String getU_password() {
		return u_password;
	}

	public void setU_password(String u_password) {
		this.u_password = u_password;
	}
	
	
	

}
