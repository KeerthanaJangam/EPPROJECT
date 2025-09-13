package com.klef.ep.services;

import java.util.List;

import javax.ejb.Remote;

import com.klef.ep.models.JobSeeker;

@Remote
public interface JobSeekerService 
{
  public String addjobseeker(JobSeeker jobseeker);
  public String updatejobseeker(JobSeeker jobseeker);
  public String deletejobseeker(int jid);
  public List<JobSeeker> viewalljss();
  public JobSeeker viewjsbyid(int jid);
  
  public JobSeeker checkjslogin(String email,String password);
  
}
