package com.klef.ep.services;

import java.util.List;

import javax.ejb.Remote;

import com.klef.ep.models.Admin;
import com.klef.ep.models.Job;
import com.klef.ep.models.JobSeeker;

@Remote
public interface AdminService
{
 public Admin checkadminlogin(String username,String password);
 public List<JobSeeker> viewalljss();
 public List<Job> viewjobs();
 
}