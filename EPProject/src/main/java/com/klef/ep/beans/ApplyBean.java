package com.klef.ep.beans;


import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;

import com.klef.ep.models.Apply;
import com.klef.ep.services.ApplyService;

@ManagedBean(name="apbean",eager=true)
public class ApplyBean
{
	@EJB(lookup="java:global/EPProject/ApplyServiceImpl!com.klef.ep.services.ApplyService")
	ApplyService service;
	
	private String name;
	private String gender;
	private int age;
	private String experience;
	private String contact;
	private String email;
	
	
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
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getExperience() {
		return experience;
	}
	public void setExperience(String experience) {
		this.experience = experience;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String add()
	{
		Apply ap = new Apply();
		ap.setName(name);
		ap.setGender(gender);
		ap.setExperience(experience);
		ap.setAge(age);
		ap.setContact(contact);
		ap.setEmail(email);
		
		service.applyjobs(ap);
		
		return "apsuccess.jsp";
	}
}
