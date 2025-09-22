package com.kce.recruitment.model;


import java.time.LocalDateTime;


public class Interview {
private int id;
private Application application;
private String interviewer;
private LocalDateTime dateTime;
private Boolean passed;
private String notes;


public Interview(int id, Application app, String interviewer, LocalDateTime dateTime) {
this.id = id;
this.application = app;
this.interviewer = interviewer;
this.dateTime = dateTime;
}


public int getId() { return id; }
public Application getApplication() { return application; }
public String getInterviewer() { return interviewer; }
public LocalDateTime getDateTime() { return dateTime; }
public Boolean getPassed() { return passed; }
public void setPassed(Boolean passed) { this.passed = passed; }
public String getNotes() { return notes; }
public void setNotes(String notes) { this.notes = notes; }


@Override
public String toString() {
return "Interview[ID=" + id + ", Applicant=" + application.getApplicant().getName() + ", Date=" + dateTime + ", Passed=" + passed + "]";
}
}