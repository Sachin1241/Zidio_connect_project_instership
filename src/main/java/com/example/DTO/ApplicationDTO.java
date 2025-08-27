package com.example.DTO;

import java.time.LocalDate;

import com.example.Enum.Status;

public class ApplicationDTO {
	
	
	public Long id;
	public Long studentId;
	public Long jobId;
	public Status status;
	public LocalDate appliedData;
	public String resumeURL;



    public ApplicationDTO(Long id, Long studentId, Long jobId, Status status, LocalDate appliedData, String resumeURL) {

		    this.id=id;
	    	this.studentId=studentId;
	    	this.jobId=jobId;
	    	this.status=status;
	    	this.appliedData=appliedData;
	    	this.resumeURL=resumeURL;
	 }


}
