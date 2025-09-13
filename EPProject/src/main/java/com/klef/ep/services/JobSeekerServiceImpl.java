package com.klef.ep.services;

import java.util.List;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.klef.ep.models.JobSeeker;


@Stateless
@TransactionManagement(TransactionManagementType.BEAN)

public class JobSeekerServiceImpl implements JobSeekerService
{

	@Override
	public String addjobseeker(JobSeeker jobseeker)
	{
	  EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
	  EntityManager em = emf.createEntityManager();
	  
	  em.getTransaction().begin();
	  em.persist(jobseeker);
	  em.getTransaction().commit();
	  
	  em.close();
	  emf.close();
	  
	  return "JobSeeker Registered Successfully";
	}

	@Override
	public String updatejobseeker(JobSeeker jobseeker) 
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		
		JobSeeker j = em.find(JobSeeker.class,jobseeker.getId());
		j.setContact(jobseeker.getContact());
		j.setName(jobseeker.getName());
		j.setSalary(jobseeker.getSalary());
		j.setPassword(jobseeker.getPassword());
		
		em.getTransaction().commit();
		em.close();
		emf.close();
		
		return "JobSeeker Updated Successfully";
		
	}

	@Override
	public String deletejobseeker(int jid) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		
		JobSeeker j = em.find(JobSeeker.class, jid);
		em.remove(j);
		em.getTransaction().commit();
		
		em.close();
		emf.close();
		
		return "JobSeeker Deleted Successfully";
	}

	@Override
	public List<JobSeeker> viewalljss() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Query qry = em.createQuery("select j from JobSeeker j");
		
		List<JobSeeker> jslist = qry.getResultList();

	    em.close();
	    emf.close();
	    
	    return jslist;
	}

	@Override
	public JobSeeker viewjsbyid(int jid) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		JobSeeker j = em.find(JobSeeker.class, jid);
		
		if(j==null)
		{
			em.close();
			emf.close();
			return null;
		}
		
		em.close();
		emf.close();
		
		return j;
	}

	@Override
	public JobSeeker checkjslogin(String email, String password) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		// e is an alias of Employee Class
		Query qry = em.createQuery("select j from JobSeeker j where j.email=? and j.password=?");
		qry.setParameter(1, email);
		qry.setParameter(2, password);
		
		//max list size is 1
		JobSeeker js = null;
		if(qry.getResultList().size()>0)
		{
			js = (JobSeeker) qry.getSingleResult();
		}
		em.close();
		emf.close();
		
		return js;
	}

	
	

}
