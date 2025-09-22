// MainApp.java - Humanized Main Class
package com.kce.recruitment.main;

import com.kce.recruitment.model.*;
import com.kce.recruitment.service.RecruitmentService;
import com.kce.recruitment.util.InputUtil;
import com.kce.recruitment.exception.*;

import java.time.LocalDateTime;
import java.util.Scanner;

public class MainApp {
    private static final RecruitmentService service = new RecruitmentService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the Recruitment & Onboarding System!");
        boolean running = true;

        while (running) {
            showMenu();
            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1": addJob(); break;
                    case "2": addApplicant(); break;
                    case "3": applyForJob(); break;
                    case "4": scheduleInterview(); break;
                    case "5": issueOffer(); break;
                    case "6": respondToOffer(); break;
                    case "7": convertToEmployee(); break;
                    case "8": viewSummary(); break;
                    case "0": running = false; System.out.println("Goodbye!"); break;
                    default: System.out.println("Invalid choice, please try again.");
                }
            } catch (ValidationException | NotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nMenu Options:");
        System.out.println("1. Add Job");
        System.out.println("2. Add Applicant");
        System.out.println("3. Apply for Job");
        System.out.println("4. Schedule Interview");
        System.out.println("5. Issue Offer");
        System.out.println("6. Accept or Reject Offer");
        System.out.println("7. Convert to Employee");
        System.out.println("8. View Summary");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addJob() {
        System.out.print("Enter job title: ");
        String title = scanner.nextLine();
        System.out.print("Enter job description: ");
        String description = scanner.nextLine();
        JobPosting job = service.addJob(title, description);
        System.out.println("Job added successfully: " + job);
    }

    private static void addApplicant() {
        try {
            System.out.print("Enter applicant name: ");
            String name = scanner.nextLine();
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine();
            InputUtil.validateEmail(email);
            Applicant applicant = service.addApplicant(name, email, phone);
            System.out.println("Applicant added: " + applicant);
        } catch (ValidationException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }

    private static void applyForJob() {
        try {
            System.out.print("Enter Job ID: ");
            int jobId = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Applicant ID: ");
            int applicantId = Integer.parseInt(scanner.nextLine());
            Application app = service.applyToJob(jobId, applicantId);
            System.out.println("Application submitted: " + app);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void scheduleInterview() {
        try {
            System.out.print("Enter Application ID: ");
            int appId = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter interviewer name: ");
            String interviewer = scanner.nextLine();
            System.out.print("Enter date & time (yyyy-MM-dd HH:mm): ");
            LocalDateTime dateTime = InputUtil.parseDateTime(scanner.nextLine(), "Interview Date/Time");
            Interview interview = service.scheduleInterview(appId, interviewer, dateTime, null, "");
            System.out.println("Interview scheduled: " + interview);
        } catch (Exception e) {
            System.out.println("Error scheduling interview: " + e.getMessage());
        }
    }

    private static void issueOffer() {
        try {
            System.out.print("Enter Application ID for Offer: ");
            int appId = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter salary amount: ");
            double salary = Double.parseDouble(scanner.nextLine());
            Offer offer = service.issueOffer(appId, salary);
            System.out.println("Offer issued: " + offer);
        } catch (Exception e) {
            System.out.println("Error issuing offer: " + e.getMessage());
        }
    }

    private static void respondToOffer() {
        try {
            System.out.print("Enter Offer ID: ");
            int offerId = Integer.parseInt(scanner.nextLine());
            System.out.print("Accept offer? (y/n): ");
            boolean accept = scanner.nextLine().equalsIgnoreCase("y");
            service.respondToOffer(offerId, accept);
            System.out.println("Offer response recorded.");
        } catch (Exception e) {
            System.out.println("Error responding to offer: " + e.getMessage());
        }
    }

    private static void convertToEmployee() {
        try {
            System.out.print("Enter Application ID to convert to Employee: ");
            int appId = Integer.parseInt(scanner.nextLine());
            Employee emp = service.convertToEmployee(appId);
            System.out.println("Converted to Employee: " + emp);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewSummary() {
        System.out.println("\nApplications Summary:");
        for (Application app : service.getAllApplications()) {
            System.out.println(app);
        }
        System.out.println("\nInterviews Summary:");
        for (Interview interview : service.getAllInterviews()) {
            System.out.println(interview);
        }
        System.out.println("\nOffers Summary:");
        for (Offer offer : service.getAllOffers()) {
            System.out.println(offer);
        }
        System.out.println("\nEmployees:");
        for (Employee emp : service.getAllEmployees()) {
            System.out.println(emp);
        }
    }
}