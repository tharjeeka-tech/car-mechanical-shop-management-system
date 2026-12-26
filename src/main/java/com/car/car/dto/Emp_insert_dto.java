package com.car.car.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class Emp_insert_dto {
	
	
	@NotBlank(message = "PLEASE ENTER THE ID.")
	private String emp_id;
	
	@NotBlank(message = "PLEASE ENTER THE NAME.")
	@Pattern(regexp = "^[A-Za-z]{1,50}$", message = "Name must be 1-50 Alphabetic Characters")
	private String emp_name;
	
	@NotBlank(message = "PLEASE ENTER THE PHONE.")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Number must be 10 digits, starts with 6-9")
	private String emp_phone;
	
	@NotBlank(message = "PLEASE ENTER THE EMAIL.")
	@Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
			+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Invalid email format")
	private String emp_email;
	
	@NotBlank(message = "PLEASE ENTER THE PASSWORD.")
	private String emp_password;

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public String getEmp_phone() {
		return emp_phone;
	}

	public void setEmp_phone(String emp_phone) {
		this.emp_phone = emp_phone;
	}

	public String getEmp_email() {
		return emp_email;
	}

	public void setEmp_email(String emp_email) {
		this.emp_email = emp_email;
	}

	public String getEmp_password() {
		return emp_password;
	}

	public void setEmp_password(String emp_password) {
		this.emp_password = emp_password;
	}


	
}
