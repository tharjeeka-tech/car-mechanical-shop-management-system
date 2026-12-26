package com.car.car.repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class User_repository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String User_insert(String u_id,String u_name,String u_phone,
			String u_email,String u_password,String idt) {
	
	StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_user_insert")
			.registerStoredProcedureParameter("u_id", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("u_name", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("u_phone", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("u_email", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("u_password", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("idt", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	
	
	query.setParameter("u_id", u_id);
	query.setParameter("u_name", u_name);
	query.setParameter("u_phone", u_phone);
	query.setParameter("u_email", u_email);
	query.setParameter("u_password", u_password);
	query.setParameter("idt",idt);
	
	query.execute();
	
	
	return (String) query.getOutputParameterValue("result");
	}
	//user login
	
	public Map<String, String>User_login(String u_phone, String u_password){
		
		StoredProcedureQuery query=entityManager.createStoredProcedureQuery("sp_user_login")
				.registerStoredProcedureParameter("u_phone", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("u_password", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class,ParameterMode.OUT)
				.registerStoredProcedureParameter("u_name", String.class,ParameterMode.OUT);
		
		query.setParameter("u_phone", u_phone);
		query.setParameter("u_password", u_password);
		
		query.execute();
		
		Map<String, String> lResult= new HashMap<String, String>();
		
		lResult.put("lResult", (String) query.getOutputParameterValue("result"));
		lResult.put("u_name", (String) query.getOutputParameterValue("u_name"));
				
				
		return lResult;
	}
	
	
	
}
