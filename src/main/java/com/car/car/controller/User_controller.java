package com.car.car.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.car.car.dto.User_insert_dto;
import com.car.car.dto.User_login_dto;
import com.car.car.repository.User_repository;

import PS.AES;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class User_controller {
	
	@Autowired
	private  User_repository user_repository;

	@GetMapping("/User_signup")    // https//localhost:8080/User_signup
	public String User_signup(Model model) {
		model.addAttribute("user_insert_dto", new User_insert_dto());
		
		return "User_signup";
	}
	
	@PostMapping("/User_signup")    
	public String User_signup(Model model,
			@Valid @ModelAttribute ("user_insert_dto") User_insert_dto user_insert_dto,
			BindingResult result) {
		
		if(result.hasErrors()) {
			return "User_signup";
		}
		
		String uPassword = AES.encrypt(user_insert_dto.getU_password());
		
		String idt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a"));
		
		String insertResult=user_repository.User_insert(user_insert_dto.getU_id(),
				                                        user_insert_dto.getU_name(),
				                                        user_insert_dto.getU_phone(),
				                                        user_insert_dto.getU_email(),
				                                        uPassword,
				                                        idt);
		
		model.addAttribute("user_insert_dto", new User_insert_dto());
		model.addAttribute("insertResult", insertResult);
		return "User_signup";
	}
	
	@GetMapping("/User_login")    // https//localhost:8080/User_login
	public String User_login(Model model) {
		model.addAttribute("user_login_dto", new User_login_dto());
		
		return "User_login";
	}
	
	@PostMapping("/User_login")    // https//localhost:8080/User_login
	public String User_login(Model model,
			@Valid @ModelAttribute("user_login_dto") User_login_dto user_login_dto,
			BindingResult result,HttpSession session) {
		
		if(result.hasErrors()) {
			
			return "User_login";
		}
	
		String lPassword= AES.encrypt(user_login_dto.getU_password());
		
		Map<String, String> logResult=user_repository.User_login(user_login_dto.getU_phone(), lPassword);
		

		String u_name= logResult.get("u_name");
		String u_id= logResult.get("u_id");
		String lResult= logResult.get("lResult");
		String u_phone=user_login_dto.getU_phone();
		
		if("LOGIN SUCCESSFULLT".equalsIgnoreCase("lResult")) {
			
			session.setAttribute("u_id", u_id);
			session.setAttribute("u_name", u_name);
			session.setAttribute("u_phone", u_phone);
			
			return "redirect:/User_dash";
			
		}else {
			model.addAttribute("user_login_dto", new User_login_dto());
			model.addAttribute("lResult", lResult);
			return "User_login";
		}
	
		
		
	}
	
	//user dash page
	@GetMapping("/User_dash")
	public String User_dash(Model model,
			HttpSession session) {
		
		String u_name=(String) session.getAttribute("u_name");
		
		if(u_name== null) {
			return "redirect:/";
		}
		model.addAttribute("u_name", u_name);
		return "User_dash";
	}
	

	//user logout page
	
	@GetMapping("/User_logout")
	public String User_logout(HttpSession session) {
		session.invalidate();
		
		return "redirect:/";
	}
	

	//user reset page
	
	@GetMapping("/User_reset")
	 public String User_reset() {
		 
		 return "User_reset";
	 }
	
	
	
	
}
