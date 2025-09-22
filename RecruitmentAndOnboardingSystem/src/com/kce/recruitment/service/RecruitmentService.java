package com.kce.recruitment.service;


import com.kce.recruitment.model.*;
import com.kce.recruitment.exception.*;


import java.time.LocalDateTime;
import java.util.*;

public class RecruitmentService {
private Map<Integer, JobPosting> jobs = new HashMap<>();
private Map<Integer, Applicant> applicants = new HashMap<>();
private Map<Integer, Application> applications = new HashMap<>();
private Map<Integer, Interview> interviews = new HashMap<>();
private Map<Integer, Offer> offers = new HashMap<>();
private Map<Integer, Employee> employees = new HashMap<>();
private int idCounter = 1;


public JobPosting addJob(String title, String description) {
JobPosting job = new JobPosting(idCounter++, title, description);
jobs.put(job.getId(), job);
return job;
}


public Applicant addApplicant(String name, String email, String phone) {
Applicant applicant = new Applicant(idCounter++, name, email, phone);
applicants.put(applicant.getId(), applicant);
return applicant;
}


public Application applyToJob(int jobId, int applicantId) throws NotFoundException {
JobPosting job = jobs.get(jobId);
Applicant applicant = applicants.get(applicantId);
if (job == null) throw new NotFoundException("Job not found");
if (applicant == null) throw new NotFoundException("Applicant not found");
Application app = new Application(idCounter++, job, applicant);
applications.put(app.getId(), app);
return app;
}


public Interview scheduleInterview(int applicationId, String interviewer, LocalDateTime dateTime, Boolean passed, String notes) throws NotFoundException {
Application app = applications.get(applicationId);
if (app == null) throw new NotFoundException("Application not found");
Interview interview = new Interview(idCounter++, app, interviewer, dateTime);
interview.setPassed(passed);
interview.setNotes(notes);
app.setStatus("interview");
interviews.put(interview.getId(), interview);
return interview;
}


public Offer issueOffer(int applicationId, double salary) throws NotFoundException {
Application app = applications.get(applicationId);
if (app == null) throw new NotFoundException("Application not found");
if (!"interview".equals(app.getStatus())) throw new ValidationException("Cannot issue offer before interview");
Offer offer = new Offer(idCounter++, app, salary);
app.setStatus("offer");
offers.put(offer.getId(), offer);
return offer;
}

public void respondToOffer(int offerId, boolean accept) throws NotFoundException {
Offer offer = offers.get(offerId);
if (offer == null) throw new NotFoundException("Offer not found");
if (accept) {
offer.accept();
offer.getApplication().setStatus("onboarding");
} else {
offer.reject();
offer.getApplication().setStatus("applied");
}
}


public Employee convertToEmployee(int applicationId) throws NotFoundException {
Application app = applications.get(applicationId);
if (app == null) throw new NotFoundException("Application not found");
if (!"onboarding".equals(app.getStatus())) throw new ValidationException("Cannot convert to employee before onboarding");
Employee emp = new Employee(idCounter++, app.getApplicant().getName(), app.getApplicant().getEmail());
employees.put(emp.getId(), emp);
app.setStatus("employee");
return emp;
}


public List<Application> getAllApplications() {
return new ArrayList<>(applications.values());
}


public List<Interview> getAllInterviews() {
return new ArrayList<>(interviews.values());
}


public List<Offer> getAllOffers() {
return new ArrayList<>(offers.values());
}


public List<Employee> getAllEmployees() {
return new ArrayList<>(employees.values());
}
}