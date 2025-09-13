package com.klef.ep.services;


import java.util.List;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.klef.ep.models.Job;
import javax.persistence.Query;


@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class JobServiceImpl  implements JobService
{
	

	public String addjob(Job j)
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		em.persist(j);
		em.getTransaction().commit();
		
		em.close();
		emf.close();
		
		return "Job Added Successfully";
	}

	@Override
	public List<Job> viewjobs() {
		// TODO Auto-generated method stub
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Query qry = em.createQuery("select e from Job e");
		List<Job> joblist=qry.getResultList();
		
		
		em.close();
		emf.close();
		
		return joblist;
	}

	
	
}
