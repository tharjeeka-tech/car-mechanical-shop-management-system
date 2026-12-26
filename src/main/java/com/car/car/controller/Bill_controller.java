package com.car.car.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.car.car.model.part_model;
import com.car.car.repository.Part_repository;

import jakarta.servlet.http.HttpSession;

@Controller
public class Bill_controller {
	
	@Autowired
	private Part_repository part_repository;
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@GetMapping("/Bill")// https//localhost:8080/Bill
	public String Bill(Model model,
			HttpSession session) {
		
		String u_name=(String) session.getAttribute("u_name");
		String u_id=(String) session.getAttribute("u_id");
		String u_phone=(String) session.getAttribute("u_phone");
		
		if(u_name==null) {
			return "redirect:/";
		}
		
		model.addAttribute("u_name", u_name);
		model.addAttribute("u_id", u_id);
		model.addAttribute("u_phone", u_phone);
		
		List<part_model> parts= part_repository.getAllPart();
		
		model.addAttribute("parts", parts);
		
		return "Bill";
	}
	
	@PostMapping("/billInsert")
	public String billInsert() {
		
		return "Bill";
	}

}
