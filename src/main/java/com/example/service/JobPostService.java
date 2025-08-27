package com.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.JobPostDTO;
import com.example.entity.JobPost;
import com.example.repository.JobPostRepository;

@Service
public class JobPostService {

    @Autowired
    private JobPostRepository jobPostRepository;

    public JobPostDTO postJob(JobPostDTO dto) {
        JobPost jobPost = new JobPost(
                dto.id,
                dto.jobTitle,
                dto.jobDescription,
                dto.jobLocation,      
                dto.jobType,
                dto.companyName,
                dto.postedByEmail,
                dto.postedDate
        );

        JobPost saved = jobPostRepository.save(jobPost);
        return mapToDTO(saved);
    }

    
    public List<JobPostDTO>getByPostedEmail(String email) {
    	return jobPostRepository.findByPostedByEmail(email).stream().map(this::mapToDTO).collect(Collectors.toList());
    	
    }
    
    public List<JobPostDTO>getByJobTitle(String jobtitle) {
    	return jobPostRepository.findByJobTitle(jobtitle).stream().map(this::mapToDTO).collect(Collectors.toList());
    	
    }
    
    public List<JobPostDTO>getByJobType(String jobType) {
    	return jobPostRepository.findByPostedByEmail(jobType).stream().map(this::mapToDTO).collect(Collectors.toList());
    	
    }
    
    public List<JobPostDTO>getByCompanyName(String CompanyName) {
    	return jobPostRepository.findByCompanyName(CompanyName).stream().map(this::mapToDTO).collect(Collectors.toList());
    	
    }
    
    
    private JobPostDTO mapToDTO(JobPost jobPost) {
        return new JobPostDTO(
                jobPost.getId(),
                jobPost.getJobTitle(),
                jobPost.getJobDescription(),
                jobPost.getJobLocation(),
                jobPost.getJobType(),
                jobPost.getCompanyName(),
                jobPost.getPostedByEmail(),
                jobPost.getPostedDate()
        );
    }
}
