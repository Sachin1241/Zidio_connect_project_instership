package com.example.entity;

import jakarta.persistence.*; // ✅ Updated
import java.time.LocalDate;
import com.example.Enum.Status;

@Entity
@Table(name = "application")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public Long studentId;
    public Long jobId;

    @Enumerated(EnumType.STRING)
    public Status status;

    public LocalDate appliedData;

    public String resumeURL; // ✅ Fixed: was incorrectly declared as Status

    // Default constructor
    public Application() {}

    // Constructor without resumeURL (optional if not needed during creation)
    public Application(Long id, Long studentId, Long jobId, Status status, LocalDate appliedData, String resumeURL) {
        this.id = id;
        this.studentId = studentId;
        this.jobId = jobId;
        this.status = status;
        this.appliedData = appliedData;
        this.resumeURL=resumeURL;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getAppliedData() {
        return appliedData;
    }

    public void setAppliedData(LocalDate appliedData) {
        this.appliedData = appliedData;
    }

    public String getResumeURL() { // ✅ Changed return type to String
        return resumeURL;
    }

    public void setResumeURL(String resumeURL) { // ✅ Changed param type to String
        this.resumeURL = resumeURL;
    }
}
