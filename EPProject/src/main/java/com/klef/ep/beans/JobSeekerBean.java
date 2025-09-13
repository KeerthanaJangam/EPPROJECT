package com.klef.ep.beans;

import java.io.IOException;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


import com.klef.ep.models.JobSeeker;
import com.klef.ep.services.JobSeekerService;

@ManagedBean(name = "jsbean",eager = true)
public class JobSeekerBean 
{
	@EJB(lookup ="java:global/EPProject/JobSeekerServiceImpl!com.klef.ep.services.JobSeekerService")
	JobSeekerService service;
	
  private int id;
  private String name;
  private String gender;
  private double salary;
  private String email;
  private String password;
  private String contact;
  
  private List<JobSeeker> jslist;
  
  public List<JobSeeker> getJslist(){
	  return service.viewalljss();
  }
  public void setJslist(List<JobSeeker> jslist) {
	  this.jslist = jslist;
  }
  
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getContact() {
	return contact;
}
public void setContact(String contact) {
	this.contact = contact;
}
  public String add()
  {
	  JobSeeker j = new JobSeeker();
	  j.setId(id);
	  j.setName(name);
	  j.setGender(gender);
	  j.setSalary(salary);
	  j.setEmail(email);
	  j.setPassword(password);
	  j.setContact(contact);
	  
	  service.addjobseeker(j);
	  
	  return "jsreg.jsf?faces-redirect=true";
  }
  
  public String delete(int jid)
  {
	  service.deletejobseeker(jid);
	  
	  return "viewalljss.jsf";
  }
  
  public String update()
  {
	  JobSeeker j = service.viewjsbyid(id);
	  if(j!=null)
	  {
		  JobSeeker js = new JobSeeker();
		  js.setId(id);
		  js.setName(name);
		  js.setContact(contact);
		  js.setPassword(password);
		  js.setSalary(salary);
		  
		  service.updatejobseeker(js);
		  
		  return "updatesuccess.jsf";
	  }
	  else
	  {
		  return "updatefail.jsf";
	  }
  }
  
  public String validatelogin() throws IOException
  {
	  FacesContext facesContext = FacesContext.getCurrentInstance();
	  ExternalContext externalContext = facesContext.getExternalContext();
	  HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
	  HttpServletResponse response = (HttpServletResponse) externalContext.getResponse();
	  
	  JobSeeker j = service.checkjslogin(email,password);
	  
	  if(j!=null) 
	  {
		  HttpSession session = request.getSession();
		  session.setAttribute("js", j);
		  
		  return "jshome.jsf";
	  }
	  else
	  {
		  return "loginfail.jsf";
	  }
  }
}
