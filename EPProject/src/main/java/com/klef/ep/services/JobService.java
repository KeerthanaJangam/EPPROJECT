package com.klef.ep.services;

import java.util.List;

import javax.ejb.Remote;

import com.klef.ep.models.Job;

@Remote
public interface JobService 
{
	public String addjob(Job j);
	public List<Job> viewjobs();
	
}
