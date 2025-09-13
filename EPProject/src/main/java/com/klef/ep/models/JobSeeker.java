package com.klef.ep.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="jobseeker_table")
public class JobSeeker implements Serializable
{
	@Id
	@Column(name="js_id")
   private int id;
	@Column(name="js_name",nullable = false,length=50)
   private String name;
	@Column(name="js_gender",nullable = false,length=10)
   private String gender;
	@Column(name="js_salary",nullable = false,precision = 10,scale=4)
   private double salary;
	@Column(name="js_email",nullable = false,length=50)
	private String email;
	@Column(name="js_password",nullable = false,length=50)
   private String password;
	@Column(name="js_contact",nullable = false,length=50,unique = true)
   private String contact;
	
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

}
