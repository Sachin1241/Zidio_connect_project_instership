package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.JobPostDTO;
import com.example.repository.JobPostRepository;
import com.example.service.JobPostService;

@RestController
@RequestMapping("/api/jobPosts")
public class JobPostController<JobPostsRepository> {
	
	@Autowired	
	private JobPostService jobPostService;
	
	@Autowired	
	private JobPostRepository   jobPostRepository ;
	
	@PostMapping
	public ResponseEntity<JobPostDTO>createJob(@RequestBody JobPostDTO dto) {
		return ResponseEntity.ok(jobPostService.postJob(dto));
	}
	
	@GetMapping("/recruiter")
	public ResponseEntity<List<JobPostDTO>>getByPostedEmail(@RequestParam String email) {
     return  ResponseEntity.ok(jobPostService.getByPostedEmail(email));
   }
	
	@GetMapping("/jobTitle")
	public ResponseEntity<List<JobPostDTO>>getByJobTiitle(@RequestParam String jobTitle) {
     return  ResponseEntity.ok(jobPostService.getByJobTitle(jobTitle));
   }
	
	@GetMapping("/jobType")
	public ResponseEntity<List<JobPostDTO>>getByJobType(@RequestParam String jobType) {
     return  ResponseEntity.ok(jobPostService.getByJobType(jobType));
   }
	@GetMapping("/companyName")
	public ResponseEntity<List<JobPostDTO>>companyName(@RequestParam String companyName) {
     return  ResponseEntity.ok(jobPostService.getByCompanyName(companyName));
   }
	
	@GetMapping ("/internal/count")
	public ResponseEntity<Long>countJobPost(){
		return ResponseEntity.ok(jobPostRepository.count());
	}
	
}


