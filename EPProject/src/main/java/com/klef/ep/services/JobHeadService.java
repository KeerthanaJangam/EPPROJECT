package com.klef.ep.services;

import java.util.List;

import javax.ejb.Remote;

import com.klef.ep.models.JobHead;

@Remote
public interface JobHeadService 
{
	
	public String addjobhead(JobHead jobhead);
	public String updatejobhead(JobHead jobhead);
	public JobHead viewjhbyid(int cid);
	
	public JobHead jobheadlogin(String username,String password);
}
	
	
