package com.klef.ep.services;


import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.klef.ep.models.Apply;


@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class ApplyServiceImpl implements  ApplyService
{

	@Override
	public String applyjobs(Apply ap)
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		 
		em.getTransaction().begin();
		em.persist(ap);
		em.getTransaction().commit();
		  
		em.close();
		emf.close();
		
		return "Job Applied Successfully";
	}
	
	
	

}
