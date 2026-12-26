package com.car.car.repository;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.car.car.dto.Part_insert_dto;
import com.car.car.model.part_model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class Part_repository {

	@PersistenceContext
	private EntityManager entityManager;
	
	public String insertPart(Part_insert_dto insertDto, String pimage) {
		
		StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_part_insert")
				.registerStoredProcedureParameter("part_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("part_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("part_details", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("part_mdate", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("part_price", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("part_stock", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("part_image", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("idt", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("part_id", insertDto.getPart_id());
		query.setParameter("emp_id", insertDto.getEmp_id());
		query.setParameter("part_name", insertDto.getPart_name());
		query.setParameter("part_details", insertDto.getPart_details());
		query.setParameter("part_mdate", insertDto.getPart_mdate());
		query.setParameter("part_price", insertDto.getPart_price());
		query.setParameter("part_stock", insertDto.getPart_stock());
		query.setParameter("part_image", pimage);
		query.setParameter("idt", java.time.LocalDateTime.now()
				.format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a")));
		
		query.execute();
		
		return (String) query.getOutputParameterValue("result");
	}
	
	@SuppressWarnings("unchecked")
	public Map<String, Object> getPartById(String part_id){
		
		StoredProcedureQuery query = entityManager
				.createStoredProcedureQuery("sp_part_get_id", part_model.class);
		
		query.registerStoredProcedureParameter("part_id", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("part_id", part_id);
		
	    boolean resultSet = query.execute();
	    
	    List<part_model> parts = new ArrayList<part_model>();
	    
	    if(resultSet) {
	    	parts= query.getResultList();
	    }
	    
	    String resultMsg =(String)  query.getOutputParameterValue("result") ;
	    
	    Map<String, Object> response = new HashMap<>();
	    
	    response.put("result",resultMsg );
	    response.put("part", parts.isEmpty() ? null : parts.get(0) );
	    
	    return response;
	}
	
	
	
	public String update_part(Part_insert_dto updateDto) {
		
		StoredProcedureQuery query = entityManager
				.createStoredProcedureQuery("sp_part_update");
		
		query.registerStoredProcedureParameter("part_id", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("part_name", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("part_details", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("part_mdate", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("part_price", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("part_stock", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("part_image", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("idt", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);

		query.setParameter("part_id", updateDto.getPart_id());
		query.setParameter("emp_id", updateDto.getEmp_id());
		query.setParameter("part_name", updateDto.getPart_name());
		query.setParameter("part_details", updateDto.getPart_details());
		query.setParameter("part_mdate", updateDto.getPart_mdate());
		query.setParameter("part_price", updateDto.getPart_price());
		query.setParameter("part_stock", updateDto.getPart_stock());
		query.setParameter("part_image", updateDto.getPart_image() == null ? "" : updateDto.getPart_image());
		query.setParameter("idt", java.time.LocalDateTime.now()
				.format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a")));
		
		query.execute();
		
		
		return (String) query.getOutputParameterValue("result");
	}
	
	//delete the part
	public String DeletePart(String part_id, String part_image) {
		
		StoredProcedureQuery query= entityManager
				.createStoredProcedureQuery("sp_part_delete");
		
		query.registerStoredProcedureParameter("part_id", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("part_id", part_id);		
		query.execute();
		
		String resultMsg= (String) query.getOutputParameterValue("result");
		
		
		//delete the from project folder, if DB delete scuccessfully
		
		if("PRODUCT IS DELETED SUCCESSFULLY".equalsIgnoreCase(resultMsg)) {
			if(part_image !=null && part_image.isBlank()) {
				File file =new File("C:\\eclipse_projects\\car\\car\\src\\main\\resources\\static\\save_img" ,
						part_image);
				if(file.exists()) {
					boolean deleted = file.delete();
					System.out.println("Image deleted:" + deleted);
				}
				
			}
			
		}
		return "resultMsg";
	}
	
	//take list
	public List<part_model> getAllPart(){
		return entityManager
				.createNativeQuery("select * from part_tbl" ,part_model.class)
				.getResultList();
		
	}
	
	
}
