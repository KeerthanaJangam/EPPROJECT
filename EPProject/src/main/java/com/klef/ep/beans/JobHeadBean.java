package com.klef.ep.beans;

import java.io.IOException;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.klef.ep.models.JobHead;
import com.klef.ep.services.JobHeadService;

@ManagedBean(name="jobheadbean",eager=true)
public class JobHeadBean 
{		
		@EJB(lookup="java:global/EPProject/JobHeadServiceImpl!com.klef.ep.services.JobHeadService")
		JobHeadService service;
		
		private int cid;
		private String name;
		private String username;
		private String company;
		private String email;
		private String password;
		private String contact;
		
		
		public int getCid() {
			return cid;
		}
		public void setCid(int cid) 
		{
			this.cid = cid;
		}
		public String getName() 
		{
			return name;
		}
		public void setName(String name) 
		{
			this.name = name;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) 
		{
			this.username = username;
		}
		public String getCompany() 
		{
			return company;
		}
		public void setCompany(String company) 
		{
			this.company = company;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) 
		{
			this.email = email;
		}
		public String getPassword() 
		{
			return password;
		}
		public void setPassword(String password) 
		{
			this.password = password;
		}
		public String getContact() 
		{
			return contact;
		}
		public void setContact(String contact) 
		{
			this.contact = contact;
		}
		
		public String add()
		{
			JobHead jh=new JobHead();
			
			jh.setCid(cid);
			jh.setName(name);
			jh.setUsername(username);
			jh.setCompany(company);
			jh.setEmail(email);
			jh.setPassword(password);
			jh.setContact(contact);
			
			service.addjobhead(jh);			
			
			return "JobHead Added Successfully";
		}
		
		public void login()	throws IOException
		{
		 	FacesContext facesContext = FacesContext.getCurrentInstance();
		 	ExternalContext externalContext = facesContext.getExternalContext();
		  
		 	HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
		 	HttpServletResponse response = (HttpServletResponse) externalContext.getResponse();
			
		JobHead jobhead=service.jobheadlogin(username, password);
			
		if(jobhead!=null)
		   {
		     HttpSession session = request.getSession();
		     session.setAttribute("jobhead", jobhead);
		    
		     response.sendRedirect("jobheadhome.jsp");
		   }
		
		else
		   {
		    response.sendRedirect("loginfail.jsp");
		   }
		}
		
		public String update()
		{
			JobHead j=service.viewjhbyid(cid);
			if(j!=null) 
			{
				JobHead jh=new JobHead();
				jh.setUsername(username);
				jh.setCompany(company);
				jh.setEmail(email);
				jh.setPassword(password);
				jh.setContact(contact);
				
				service.updatejobhead(jh);
				
				return "UPDATED";
			}
			else
			{
				return "fail in update";
			}
		}			
}
		
		
		
		
		
		

