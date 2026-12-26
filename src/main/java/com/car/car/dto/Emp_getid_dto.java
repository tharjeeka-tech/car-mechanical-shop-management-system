package com.car.car.dto;

import jakarta.validation.constraints.NotBlank;

public class Emp_getid_dto {
	
	@NotBlank
	private String emp_id;

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}
	
	

}
