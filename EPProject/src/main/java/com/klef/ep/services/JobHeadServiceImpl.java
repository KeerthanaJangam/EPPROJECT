package com.klef.ep.services;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.klef.ep.models.JobHead;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class JobHeadServiceImpl implements JobHeadService
{

	@Override
	public String addjobhead(JobHead jobhead) 
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		em.persist(jobhead); 
		em.getTransaction().commit();
		
		em.close();
		emf.close();
		
		return "JobHead Added Successfully";
	}

	@Override
	public JobHead jobheadlogin(String username, String password) 
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Query qry = em.createQuery("select j from JobHead j where j.username=? and j.password=?");
		qry.setParameter(1,username);
		qry.setParameter(2,password);
		
		JobHead jh=null;
		if(qry.getResultList().size()>0)
		{
			jh=(JobHead) qry.getSingleResult();
			
		}
		
		em.close();
		emf.close();
		
		return jh;
	}

	@Override
	public String updatejobhead(JobHead jobhead) {
		// TODO Auto-generated method stub
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		JobHead jj=em.find(JobHead.class, jobhead.getCid());
		jj.setUsername(jobhead.getUsername());
		jj.setCompany(jobhead.getCompany());
		jj.setEmail(jobhead.getEmail());
		jj.setPassword(jobhead.getPassword());
		jj.setContact(jobhead.getContact());
		
		em.getTransaction().commit();
		em.close();
		emf.close();
		
		
		return "Profile Updated Successfully";
	}

	@Override
	public JobHead viewjhbyid(int cid) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		JobHead j=em.find(JobHead.class,cid);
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
	
}
