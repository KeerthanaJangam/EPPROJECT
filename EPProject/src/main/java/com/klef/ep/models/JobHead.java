package com.klef.ep.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="jobhead_table")
public class JobHead implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@Column(name="jh_id")
	private int cid;
	@Column(name="jh_name",nullable = false,length = 40)
	private String name;
	@Column(name="jh_username",nullable = false,length=30)
	private String username;
	@Column(name="jh_company",nullable = false,length = 30)
	private String company;
	@Column(name="jh_email",nullable =false,length = 50,unique=true)
	private String email;
	@Column(name="jh_password",nullable = false,length = 50,unique = true)
	private String password;
	@Column(name="jh_contact",nullable = false,length = 20,unique = true)
	private String contact;
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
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
