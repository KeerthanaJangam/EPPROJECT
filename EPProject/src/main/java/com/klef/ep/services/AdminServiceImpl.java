package com.klef.ep.services;

import java.util.List;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.klef.ep.models.Admin;
import com.klef.ep.models.Job;
import com.klef.ep.models.JobSeeker;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class AdminServiceImpl implements AdminService
{

	@Override
	public Admin checkadminlogin(String username, String password) 
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Query qry = em.createQuery("select a from Admin a where a.username=? and a.password=?");
		qry.setParameter(1, username);
		qry.setParameter(2, password);
		
		Admin admin = null;
		
		if(qry.getResultList().size()>0)
		{
			admin = (Admin) qry.getSingleResult();
		}
		em.close();
		emf.close();
		return admin;
	}
	
	public List<JobSeeker> viewalljss()
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Query qry =  em.createQuery("select j from JobSeeker j");
		List<JobSeeker> jslist = qry.getResultList();
		
		em.close();
		emf.close();
		
		return jslist;
	}

	@Override
	public List<Job> viewjobs()
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Query qry = em.createQuery("select e from Job e");
		List<Job> joblist=qry.getResultList();
		
		
		em.close();
		emf.close();
		
		return joblist;
	}
}
	