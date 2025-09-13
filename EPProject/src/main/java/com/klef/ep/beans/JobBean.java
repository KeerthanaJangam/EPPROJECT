package com.klef.ep.beans;


import java.util.List;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;

import com.klef.ep.models.Job;
import com.klef.ep.services.JobService;

@ManagedBean(name = "jobbean",eager = true)
public class JobBean
{
	@EJB(lookup="java:global/EPProject/JobServiceImpl!com.klef.ep.services.JobService")
	JobService service;
	
	private String rolename;
	private String roletype;
	private String description;
	private String Company;
	private String annualctc;
	private String graduation;
	private String skill;
	private String location;
	
	private List<Job> joblist;
	
	
	
	public List<Job> getJoblist() {
		return service.viewjobs();
	}
	public void setJoblist(List<Job> joblist) {
		this.joblist = joblist;
	}
	public String getRolename() {
		return rolename;
	}
	public void setRolename(String rolename) {
		this.rolename = rolename;
	}
	public String getRoletype() {
		return roletype;
	}
	public void setRoletype(String roletype) {
		this.roletype = roletype;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCompany() {
		return Company;
	}
	public void setCompany(String company) {
		Company = company;
	}
	public String getAnnualctc() {
		return annualctc;
	}
	public void setAnnualctc(String annualctc) {
		this.annualctc = annualctc;
	}
	public String getGraduation() {
		return graduation;
	}
	public void setGraduation(String graduation) {
		this.graduation = graduation;
	}
	public String getSkill() {
		return skill;
	}
	public void setSkill(String skill) {
		this.skill = skill;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	
	public String add()
	{
		Job j = new Job();
		j.setRolename(rolename);
		j.setRoletype(roletype);
		j.setDescription(description);
		j.setCompany(Company);
		j.setAnnualctc(annualctc);
		j.setGraduation(graduation);
		j.setSkill(skill);
		j.setLocation(location);
		
		service.addjob(j);
		
		return "addjobsuccess.jsp";
	}
	
}
