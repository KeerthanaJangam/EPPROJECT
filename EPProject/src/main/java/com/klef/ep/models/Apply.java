package com.klef.ep.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="apply_table")
public class Apply implements Serializable
{
	@Id
	@Column(name="ap_name",nullable = false,length=30)
	private String name;
	@Column(name="ep_gender",nullable = false,length=30)
	private String gender;
	@Column(name="ap_age",nullable = false)
	private int age;
	@Column(name = "ap_experience",nullable = false,length=30)
	private String experience;
	@Column(name = "ap_contact",nullable = false,length = 50,unique = true)
	private String contact;
	@Column(name="ap_email",nullable = false,length=30)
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
}
