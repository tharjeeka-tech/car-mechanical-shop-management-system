package com.car.car.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.car.car.dto.Emp_getid_dto;
import com.car.car.dto.Emp_insert_dto;
import com.car.car.dto.Emp_login_dto;
import com.car.car.model.emp_model;
import com.car.car.repository.Emp_repository;


import PS.AES;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@Controller     // https//localhost:8080/Emp_signup
public class Emp_controller {
	
	@Autowired
	private Emp_repository emp_repository;
	
	@GetMapping("/Emp_signup")
	public String Emp_signup(Model model) {
		model.addAttribute("emp_insert_dto", new Emp_insert_dto());
		
		return "Emp_signup";
	}
	
	
	@PostMapping("/Emp_signup")
	public String Emp_signup(Model model,
			@Valid @ModelAttribute("emp_insert_dto") Emp_insert_dto emp_insert_dto,
			BindingResult result) {
		
		// check the error, based on dto validation
		if(result.hasErrors()) {
			return "Emp_signup";
		}
		

		String role;
		if (emp_insert_dto.getEmp_email().endsWith(".a@kaashi.com")) {
			role = "Admin";

		} else if (emp_insert_dto.getEmp_email().endsWith(".e@kaashi.com")) {
			role = "Employee";

		} else {
			model.addAttribute("sp_signup_result",
					"Invalid email domain. Use .a@kaashi.com(Admin) or .e@kaashi.com(Employee).");
			return "Emp_signup";
		}
		
		String spassword = AES.encrypt(emp_insert_dto.getEmp_password());

		String idt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a"));
		
		String insertResult= emp_repository.emp_insert(emp_insert_dto.getEmp_id(),
				                                       emp_insert_dto.getEmp_name(),
				                                       emp_insert_dto.getEmp_phone(), 
				                                       emp_insert_dto.getEmp_email(), 
				                                       spassword,
			                                           role, 
				                                       idt);
		
		model.addAttribute("emp_insert_dto", new Emp_insert_dto());
		model.addAttribute("insertResult", insertResult);
		
		return "Emp_signup";
	}
	
	@GetMapping("/Emp_login")
	public String Emp_login(Model model) {
		model.addAttribute("emp_login_dto", new Emp_login_dto());
		
		return "Emp_login";
	}
	
	
	@PostMapping("/Emp_login")
	public String Emp_login(Model model,
			@Valid @ModelAttribute("Emp_login_dto") Emp_login_dto emp_login_dto,
			BindingResult result, HttpSession session) {
		
		if(result.hasErrors()) {
			return "Emp_login";
		}
	
		String lpassword= AES.encrypt(emp_login_dto.getEmp_password());
		
		Map<String, String> lResult =emp_repository.Emp_login(emp_login_dto.getEmp_email(), 
				                           lpassword);
		
		String logResult= lResult.get("result");
		String emp_name= lResult.get("emp_name");
		String emp_role= lResult.get("emp_role");
		
		
		if("LOGIN SUCCESSFULLY".equalsIgnoreCase(logResult)) {
			if("Admin".equalsIgnoreCase(emp_role)) {
				session.setAttribute("emp_name", emp_name);
				
				return "redirect:/Emp_dash";
			}else {
				model.addAttribute("emp_login_dto", new Emp_login_dto());
				model.addAttribute("error", "ONLY ADMIN CAN ENTER.");
				return "Emp_login";
			}
			
		}else {
			model.addAttribute("emp_login_dto", new Emp_login_dto());
			model.addAttribute("error",logResult);
			return "Emp_login";
		}	
		
	}
	
	@GetMapping("/Emp_dash")
	public String Emp_dash(HttpSession session, Model model) {
		String emp_name=(String) session.getAttribute("emp_name");
		
		if(emp_name==null) {
			return "redirect:/Emp_login";
		}
		
		model.addAttribute("emp_name", emp_name);
		return "Emp_dash";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();    //clear session
		
		return "redirect:/Emp_login";
	}
	
	@GetMapping("/Emp_reset")     // https//localhost:8080/Emp_reset
	public String showEmp_reset(Model model) {
		model.addAttribute("editDto", new Emp_insert_dto());
		model.addAttribute("getDto", new Emp_getid_dto());
		model.addAttribute("deleteDto", new Emp_getid_dto());
		
		return "Emp_reset";
	}
	
	@PostMapping("/Emp_reset")
	public String processEmp_reset(Model model,
			 @Valid @ModelAttribute("getDto") Emp_getid_dto getDto,
			 BindingResult result) {
		
		if(result.hasErrors()) {
			
//			model.addAttribute("editDto", new Emp_insert_dto());
//			model.addAttribute("deleteDto", new Emp_getid_dto());
			 model.addAttribute("getDto", getDto);
			return "Emp_reset";
		}
		
		List<emp_model> emps = emp_repository.Emp_get_id(getDto.getEmp_id());
		model.addAttribute("getDto", getDto);
		model.addAttribute("deleteDto", new Emp_getid_dto());
		
		if(emps.isEmpty()) {
			model.addAttribute("res", "No data found");
			model.addAttribute("editDto", new Emp_insert_dto());
		}else {
			emp_model emp = emps.get(0); // take one by one
			
			if(emp.getEmp_password() !=null) {
				emp.setEmp_password(PS.AES.decrypt(emp.getEmp_password()));
				
			}
			
			//emp_model editDto=new emp_model();
			
			Emp_insert_dto editDto = new Emp_insert_dto();
			
			editDto.setEmp_id(emp.getEmp_id());
			editDto.setEmp_name(emp.getEmp_name());
			editDto.setEmp_phone(emp.getEmp_phone());
			editDto.setEmp_email(emp.getEmp_email());
			editDto.setEmp_password(emp.getEmp_password());
			
			//editDto.setEmp_role(emp.getEmp_role());
			
			
			model.addAttribute("emps",emps);  // for listing details only
			model.addAttribute("editDto", editDto);
			model.addAttribute("res", "Data fetched");
		}

		
		return "Emp_reset";
	}
	

	
	@PostMapping("/Emp_update")
	public String Emp_update(Model model,
			@Valid @ModelAttribute("editDto") Emp_insert_dto editDto,
			BindingResult result) {
		
		model.addAttribute("getDto", new Emp_getid_dto());
		model.addAttribute("deleteDto", new Emp_getid_dto());
		
		if(result.hasErrors()) {
			model.addAttribute("res", "❌ Validation failed. fix the errors below");
		//	model.addAttribute("getDto", getDto); // IMPORTANT
			return "Emp_reset";
		}
		
		try{
			String result1 =emp_repository.emp_update(editDto);
			model.addAttribute("res", result1);
			model.addAttribute("editDto", editDto);
		}
		catch(IllegalArgumentException ex) {
			model.addAttribute("res", ex.getMessage());
		}
		
		return "Emp_reset";
	}
	
	@PostMapping("/Emp_delete")
	public String Emp_delete(Model model,
			@Valid @ModelAttribute("deleteDto") Emp_getid_dto deleteDto,
			BindingResult result) {
		
		model.addAttribute("getDto", new Emp_getid_dto()); // these 2 r add for avoid null
		model.addAttribute("editDto", new Emp_insert_dto()); // these 2 r add for avoid null
		
		if(result.hasErrors()) {
			model.addAttribute("res", "Validation failed");
			
			return "Emp_reset";
		}
		String result1= emp_repository.emp_delete(deleteDto.getEmp_id());
		
		model.addAttribute("res", result1);  //give result
		model.addAttribute("deleteDto", new Emp_getid_dto()); //finally refresh the page
		
		return "Emp_reset";
	}
	
	
	@GetMapping("/Emp_all")
	public String Emp_all(Model model) {
		List<emp_model> emps =emp_repository.Emp_all();
		
		for(emp_model emp : emps) {
			String encrypt =emp.getEmp_password();
			String decrypt =AES.decrypt(encrypt);
			emp.setEmp_password(decrypt);
			
		}
		model.addAttribute("allEmp", emps);
		return "Emp_all";
	}

	

}
