package com.car.car.dto;

import jakarta.validation.constraints.NotBlank;

public class User_getid_dto {

	
	@NotBlank(message = "Please Enter the UserID")
	private String u_id;

	public String getU_id() {
		return u_id;
	}

	public void setU_id(String u_id) {
		this.u_id = u_id;
	}
	
	
}
