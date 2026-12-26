package com.car.car.dto;

import jakarta.validation.constraints.NotBlank;

public class part_get_dto {
	
	
	@NotBlank(message = "PLEASE ENTER THE PART ID.")
	private String part_id;

	public String getPart_id() {
		return part_id;
	}

	public void setPart_id(String part_id) {
		this.part_id = part_id;
	}
	
	

}
