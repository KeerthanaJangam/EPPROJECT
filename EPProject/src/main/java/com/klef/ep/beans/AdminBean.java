package com.klef.ep.beans;

import java.io.IOException;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.klef.ep.models.Admin;
import com.klef.ep.services.AdminService;

@ManagedBean(name = "adminbean",eager = true)
public class AdminBean 
{
	@EJB(lookup="java:global/EPProject/AdminServiceImpl!com.klef.ep.services.AdminService")
	AdminService adminservice;
	
	private String username;
	private String password;
	
	public String getUsername() 
	{
		return username;
	}
	
	@Override
	public String toString() 
	{
		return "AdminBean [username=" + username + ", password=" + password + "]";
	}

	public void setUsername(String username) 
	{
		this.username = username;
	}
	public String getPassword() 
	{
		return password;
	}
	public void setPassword(String password) 
	{
		this.password = password;
	}
	
	public void validateadminlogin() throws IOException
	{
		FacesContext fc = FacesContext.getCurrentInstance();
		ExternalContext ec = fc.getExternalContext();
		
		HttpServletRequest request = (HttpServletRequest) ec.getRequest();
		HttpServletResponse response = (HttpServletResponse) ec.getResponse();
		
		Admin admin = adminservice.checkadminlogin(username, password);
		
		if(admin!=null)
		{
			HttpSession session = request.getSession();
			session.setAttribute("admin", admin);
			
			response.sendRedirect("adminhome.jsp");
		}
		else
		{
			response.sendRedirect("adminlogin.jsf");
		}
	}
}