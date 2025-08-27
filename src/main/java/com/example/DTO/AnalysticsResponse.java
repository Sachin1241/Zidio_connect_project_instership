package com.example.DTO;

public class AnalysticsResponse {
	public Long totalAuth;
    public Long totalstudents;
    public Long totalrecruiters;
    public Long totaljobPosts;
    public Long totalapplications;
    public Long totaladmins;
    public Long totalemail;
    public Long totalfileUpload;
    public Long totalSubscriptionPlane;
    public Long totalPayment;
    public Long totalUserPaymentStatus;

    public AnalysticsResponse(
    		Long totalstudents,
    		Long totalrecruiters,
    		Long totaljobPosts,
            Long totalapplications,
            Long totaladmins,
            Long  totalemail,
            Long totalfileUpload,
            Long totalSubscriptionPlane,
            Long totalPayment,
            Long totalUserPaymentStatus,
            Long totalAuth)
    {
        this.totalstudents = totalstudents;
        this.totalrecruiters = totalrecruiters;
        this.totaljobPosts = totaljobPosts;
        this.totalapplications =totalapplications;
        this.totaladmins = totaladmins;
        this.totalemail = totalemail;
        this.totalfileUpload = totalfileUpload;
        this.totalSubscriptionPlane= totalSubscriptionPlane;
        this.totalPayment=totalPayment;
        this.totalUserPaymentStatus=totalUserPaymentStatus;
        this.totalAuth=totalAuth;
        			
    }

   
}
