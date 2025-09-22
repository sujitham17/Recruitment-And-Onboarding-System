package com.kce.recruitment.model;


public class Application {
private int id;
private JobPosting job;
private Applicant applicant;
private String status; // applied, interview, offer, onboarding, employee


public Application(int id, JobPosting job, Applicant applicant) {
this.id = id;
this.job = job;
this.applicant = applicant;
this.status = "applied";
}


public int getId() { return id; }
public JobPosting getJob() { return job; }
public Applicant getApplicant() { return applicant; }
public String getStatus() { return status; }
public void setStatus(String status) { this.status = status; }


@Override
public String toString() {
return "Application[ID=" + id + ", Applicant=" + applicant.getName() + ", Job=" + job.getTitle() + ", Status=" + status + "]";
}
}