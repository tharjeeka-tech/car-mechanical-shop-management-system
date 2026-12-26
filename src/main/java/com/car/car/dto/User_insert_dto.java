package com.car.car.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class User_insert_dto {
	
	@NotBlank(message = "Please Enter the UserID")
	private String u_id;
	
	@NotBlank(message = "Please Enter the UserName")
	@Pattern(regexp = "^[A-Za-z]{1,50}$", message = "Name must be 1-50 Alphabetic Characters")
	private String u_name;
	
	@NotBlank(message = "Please Enter the UserPhone")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Number must be 10 digits, starts with 6-9")
	private String u_phone;
	
	@NotBlank(message = "Please Enter the UserEmail")
	@Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
			+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Invalid email formate")
	private String u_email;
	
	@NotBlank(message = "Please Enter the UserPassword")
	private String u_password;

	public String getU_id() {
		return u_id;
	}

	public void setU_id(String u_id) {
		this.u_id = u_id;
	}

	public String getU_name() {
		return u_name;
	}

	public void setU_name(String u_name) {
		this.u_name = u_name;
	}

	public String getU_phone() {
		return u_phone;
	}

	public void setU_phone(String u_phone) {
		this.u_phone = u_phone;
	}

	public String getU_email() {
		return u_email;
	}

	public void setU_email(String u_email) {
		this.u_email = u_email;
	}

	public String getU_password() {
		return u_password;
	}

	public void setU_password(String u_password) {
		this.u_password = u_password;
	}
	
	
	
	

}
