package com.klef.ep.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="job_table")
public class Job implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@Column(name="jh_rolename",length = 50)
	private String rolename;
	@Column(name="jh_roletype",nullable = false,length= 50)
	private String roletype;
	@Column(name="jh_description",nullable = false,length = 50)
	private String description;
	@Column(name="jh_Company",nullable = false,length = 50)
	private String Company;
	@Column(name="jh_annualctc",nullable = false,length = 50)
	private String annualctc;
	@Column(name="jh_graduation",nullable = false,length = 50)
	private String graduation;
	@Column(name="jh_skill",nullable = false,length = 50)
	private String skill;
	@Column(name="jh_location",nullable = false,length = 50)
	private String location;
	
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
}
