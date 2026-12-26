package com.car.car.controller;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.car.car.dto.Part_insert_dto;
import com.car.car.model.emp_model;
import com.car.car.model.part_model;
import com.car.car.repository.Emp_repository;
import com.car.car.repository.Part_repository;

import jakarta.validation.Valid;

@Controller
public class Part_controller {

	@Autowired
	private Part_repository part_repository;

	@Autowired
	private Emp_repository emp_repository;

	private static final String UPLOAD_IMG =
			"C:\\eclipse_projects\\car\\car\\src\\main\\resources\\static\\save_img";

	@GetMapping("/Part") // https//localhost:8080/Part
	public String Part(Model model) {
		 List<part_model> parts = part_repository.getAllPart();
		 List<emp_model>admins= emp_repository.Emp_admin();
		 
		  model.addAttribute("admins", admins); 
		  model.addAttribute("parts", parts); //make as list type to using to another page
		  model.addAttribute("partDto", new Part_insert_dto()); //refresh
		return "Part";
	}
	

	@PostMapping("/Part")
	public String insertPart(Model model,
			@Valid @ModelAttribute("partDto") Part_insert_dto partDto,
			BindingResult resultBinding, 
			@RequestParam("pimageFile") MultipartFile pimageFile) {
		
		if(resultBinding.hasErrors()) {
			List<emp_model>admins= emp_repository.Emp_admin();
			model.addAttribute("admins", admins);
			return "Part";
		}
		
		String imageName =null;
		
		try {
			if(!pimageFile.isEmpty()) {
				imageName= pimageFile.getOriginalFilename();
				//take file name
				
				File uploadimg =new File(UPLOAD_IMG);
				if(!uploadimg.exists()) {  //if there is no folder , then create it
					uploadimg.mkdirs();
			}
				Path path = Paths.get(UPLOAD_IMG,imageName);
				pimageFile.transferTo(path.toFile());
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
			
			 List<emp_model>admins= emp_repository.Emp_admin();
			 
			 model.addAttribute("res","❌ Image uploaded failed." + e.getMessage());
			 model.addAttribute("admins", admins);			 
			 return "Part";
		}	
		//use to put in db, and add the result(sp result) in model
		 String res= part_repository.insertPart(partDto, imageName);
		 model.addAttribute("res", res);		 
		 
		 List<emp_model>admins= emp_repository.Emp_admin();
		 model.addAttribute("admins", admins);
		 model.addAttribute("partDto", new Part_insert_dto());  //refresh
		 model.addAttribute("parts", part_repository.getAllPart());  //while insert, show below as table		 
		 return "Part";
	}
	
	@PostMapping("/search")
	public String searchPart(Model model,
			   @RequestParam("part_id") String part_id) {
		
		Map<String, Object> res= part_repository.getPartById(part_id);
		
		part_model part= (part_model) res.get("part");
		
		String resultMsg = (String)res.get("result");
		
		if(part !=null) {
			
			Part_insert_dto insertDto = new Part_insert_dto();
			
			insertDto.setPart_id(part.getPart_id());
			insertDto.setEmp_id(part.getEmp_id());
			insertDto.setPart_name(part.getPart_name());
			insertDto.setPart_details(part.getPart_details());
			insertDto.setPart_mdate(part.getPart_mdate());
			insertDto.setPart_price(part.getPart_price());
			insertDto.setPart_stock(part.getPart_stock());
			insertDto.setPart_image(part.getPart_image());
			
			model.addAttribute("partDto", insertDto);
			//here we can msg also
			
		}else {
			model.addAttribute("partDto", new Part_insert_dto());
			//if there is no data, then refresh it
		}
		model.addAttribute("res", resultMsg);
		model.addAttribute("admins", emp_repository.Emp_admin()); 
		model.addAttribute("parts", part_repository.getAllPart());  //while insert, show below as table
			
		return "Part";
	}
	
	@PostMapping("/update")
	public String updatePart(Model model,
			@RequestParam("pimageFile") MultipartFile pimageFile,
			@Valid @ModelAttribute("partDto") Part_insert_dto partDto,
			BindingResult bindingResult) {
		
		//validation
		if(bindingResult.hasErrors()) {
			model.addAttribute("res", "Validation failed");
			model.addAttribute("admins", emp_repository.Emp_admin());
					
			return "part";
		}
				
			try {
				//take old file
				String oldImageName = partDto.getPart_image();
				
				if(!pimageFile.isEmpty()) {
					//set new file
					String newFileName = pimageFile.getOriginalFilename();
					
					//save file
					File saveFile= new File(UPLOAD_IMG, newFileName);
					pimageFile.transferTo(saveFile);
					
					//delete old image
					if(oldImageName  !=null  &&  !oldImageName.isBlank()) {
						File oldFile = new File(UPLOAD_IMG, oldImageName);
						
						if(oldFile.exists()) {
							boolean deleted = oldFile.delete();
							System.out.println("Deleted old file: " + deleted);
							
						}
					}
					//save new file in db 
					partDto.setPart_image(newFileName);
				}
				
				//to save in db
	    		 String res = part_repository.update_part(partDto);
//				 model.addAttribute("result", res);
	    		 if(!res.equalsIgnoreCase("Updated Successfully")) {
	    			    model.addAttribute("res", res);
	    			    model.addAttribute("admins", emp_repository.Emp_admin());
	    			    model.addAttribute("parts", part_repository.getAllPart());
	    			    return "part";
	    			}			
				
			}
			catch(Exception e) {
				e.printStackTrace();
				model.addAttribute("res","Error updating part : " + e.getMessage());

			}
			model.addAttribute("admins", emp_repository.Emp_admin());
			model.addAttribute("partDto", new Part_insert_dto());
			model.addAttribute("parts", part_repository.getAllPart());
		
		return "Part";
	}
	
	@PostMapping("/part_delete")
	public String deletePart(Model model,
			@RequestParam("part_id") String part_id,
			@RequestParam("part_image") String part_image) {
		
		try {
			String result =part_repository.DeletePart(part_id, part_image);
			
			model.addAttribute("res", result);
			
		}catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("result","Error deleted: "+ e.getMessage());
		}
		
		model.addAttribute("admins", emp_repository.Emp_admin());
		model.addAttribute("partDto", new Part_insert_dto());
		model.addAttribute("parts", part_repository.getAllPart());
		return "part";
	}

}
