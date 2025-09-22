package com.kce.recruitment.model;


public class OnboardingTask {
private int id;
private Employee employee;
private String task;
private boolean completed;


public OnboardingTask(int id, Employee employee, String task) {
this.id = id;
this.employee = employee;
this.task = task;
this.completed = false;
}


public int getId() { return id; }
public Employee getEmployee() { return employee; }
public String getTask() { return task; }
public boolean isCompleted() { return completed; }
public void markComplete() { this.completed = true; }


@Override
public String toString() {
return "OnboardingTask[Task='" + task + "', Employee=" + employee.getName() + ", Completed=" + completed + "]";
}
}