package com.car.car.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "part_tbl")
public class part_model {
	
	@Id
	private String part_id;
	private String emp_id;
	private String part_name;
	private String part_details;
	private String part_mdate;
	private String part_price;
	private String part_stock;
	private String part_image;
	private String idt;
	
	public part_model() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getPart_id() {
		return part_id;
	}

	public void setPart_id(String part_id) {
		this.part_id = part_id;
	}

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String getPart_name() {
		return part_name;
	}

	public void setPart_name(String part_name) {
		this.part_name = part_name;
	}

	public String getPart_details() {
		return part_details;
	}

	public void setPart_details(String part_details) {
		this.part_details = part_details;
	}

	public String getPart_mdate() {
		return part_mdate;
	}

	public void setPart_mdate(String part_mdate) {
		this.part_mdate = part_mdate;
	}

	public String getPart_price() {
		return part_price;
	}

	public void setPart_price(String part_price) {
		this.part_price = part_price;
	}

	public String getPart_stock() {
		return part_stock;
	}

	public void setPart_stock(String part_stock) {
		this.part_stock = part_stock;
	}

	public String getPart_image() {
		return part_image;
	}

	public void setPart_image(String part_image) {
		this.part_image = part_image;
	}

	public String getIdt() {
		return idt;
	}

	public void setIdt(String idt) {
		this.idt = idt;
	}
	

}
