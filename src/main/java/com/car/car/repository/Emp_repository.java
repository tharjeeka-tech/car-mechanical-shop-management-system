package com.car.car.repository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.car.car.dto.Emp_insert_dto;
import com.car.car.model.emp_model;

import PS.AES;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository      //repo is use to do crud operation
public class Emp_repository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String emp_insert(String emp_id,String emp_name,String emp_phone,
			                 String emp_email,String emp_password,
			                 String emp_role,String idt) {
		
		StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_emp_insert")
				.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("emp_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("emp_phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("emp_email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("emp_password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("emp_role", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("idt", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		// this is use to setting the table
		query.setParameter("emp_id", emp_id);
		query.setParameter("emp_name", emp_name);
		query.setParameter("emp_phone", emp_phone);
		query.setParameter("emp_email", emp_email);
		query.setParameter("emp_password", emp_password);
		query.setParameter("emp_role", emp_role);
		query.setParameter("idt", idt);
		
		query.execute();
		
		return (String) query.getOutputParameterValue("result");
	}

	//login page
	public Map<String, String>Emp_login(String emp_email,String emp_password){
		
		StoredProcedureQuery query=entityManager.createStoredProcedureQuery("sp_emp_login")
				.registerStoredProcedureParameter("emp_email", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("emp_password", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class,ParameterMode.OUT)
				.registerStoredProcedureParameter("emp_name", String.class,ParameterMode.OUT)
				.registerStoredProcedureParameter("emp_role", String.class,ParameterMode.OUT);
		
		query.setParameter("emp_email", emp_email);
		query.setParameter("emp_password", emp_password);
		
		query.execute();
		
		Map<String,String>result=new HashMap<String,String>();
		
		result.put("result", (String) query.getOutputParameterValue("result"));
		result.put("emp_name", (String) query.getOutputParameterValue("emp_name"));
		result.put("emp_role", (String) query.getOutputParameterValue("emp_role"));
		
		return result;
	}
	
	// this method is using for without any output
	
	@SuppressWarnings("unchecked")   // this annotation is helps to avoid unwanted warning
	public List<emp_model>Emp_get_id(String emp_id){
		
		StoredProcedureQuery query= entityManager
				.createStoredProcedureQuery("sp_emp_id", emp_model.class)
				.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN)
				.setParameter("emp_id", emp_id);
		
		return query.getResultList();
	}
	
	@SuppressWarnings("unchecked")
	public List<emp_model>Emp_admin(){
		
		return entityManager.createNativeQuery("select * from emp_tbl where emp_role='Admin'", emp_model.class)
				.getResultList();
	}
	
	@SuppressWarnings("unchecked")
	public List<emp_model>Emp_all(){
		
		StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_emp_all", emp_model.class);
		
		return query.getResultList();
	}
	
	
	
	//update
	
	public String emp_update(Emp_insert_dto dto) {

    StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_emp_update");


String role;
if (dto.getEmp_email().endsWith(".a@kaashi.com")) {
	role = "Admin";

} else if (dto.getEmp_email().endsWith(".e@kaashi.com")) {
	role = "Employee";

} else {
	
	throw new IllegalArgumentException("Invalid email domain."
			+ " Use .a@kaashi.com(Admin) or .e@kaashi.com(Employee).");
	
}

String spassword = AES.encrypt(dto.getEmp_password());

String idt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a"));


query.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN);
query.registerStoredProcedureParameter("emp_name", String.class, ParameterMode.IN);
query.registerStoredProcedureParameter("emp_phone", String.class, ParameterMode.IN);
query.registerStoredProcedureParameter("emp_email", String.class, ParameterMode.IN);
query.registerStoredProcedureParameter("emp_password", String.class, ParameterMode.IN);
query.registerStoredProcedureParameter("emp_role", String.class, ParameterMode.IN);
query.registerStoredProcedureParameter("idt", String.class, ParameterMode.IN);
query.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);

// this is use to setting the table
query.setParameter("emp_id", dto.getEmp_id());
query.setParameter("emp_name", dto.getEmp_name());
query.setParameter("emp_phone", dto.getEmp_phone());
query.setParameter("emp_email", dto.getEmp_email());
query.setParameter("emp_password", spassword);
query.setParameter("emp_role", role);
query.setParameter("idt", idt);

query.execute();

return (String) query.getOutputParameterValue("result");
}

	//delete
	public String emp_delete(String emp_id) {

	    StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_emp_update");


	    query.registerStoredProcedureParameter("emp_id", String.class, ParameterMode.IN);
	    query.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	    
	    
	    query.setParameter("emp_id", emp_id);
	    
	    query.execute();
	   
	    return (String) query.getOutputParameterValue("result");
	
}
	
	
	
}










