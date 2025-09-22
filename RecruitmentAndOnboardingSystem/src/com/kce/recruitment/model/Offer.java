package com.kce.recruitment.model;


public class Offer {
private int id;
private Application application;
private double salary;
private boolean accepted;


public Offer(int id, Application application, double salary) {
this.id = id;
this.application = application;
this.salary = salary;
this.accepted = false;
}


public int getId() { return id; }
public Application getApplication() { return application; }
public double getSalary() { return salary; }
public boolean isAccepted() { return accepted; }
public void accept() { this.accepted = true; }
public void reject() { this.accepted = false; }


@Override
public String toString() {
return "Offer[ID=" + id + ", Applicant=" + application.getApplicant().getName() + ", Salary=" + salary + ", Accepted=" + accepted + "]";
}
}