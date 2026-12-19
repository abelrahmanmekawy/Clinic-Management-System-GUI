package com.clinic.clinicmanagementsystemgui;

    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author husse
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    // 1. Initialize the Brain
    HospitalSystem system = new HospitalSystem();
    Scanner input = new Scanner(System.in);
    
    System.out.println("WELCOME TO THE HOSPITAL SYSTEM");

    while (true) {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Login as Admin");    // id, name, username, password
        System.out.println("2. Login as Doctor");   // id, name, username, password, phone, specialization, department
        System.out.println("3. Login as Patient");  // id, name, username, password, phone, age, gender, assignedDoctorID
        System.out.println("4. Exit");
        System.out.print("Choice: ");

        // Handling the choice safely
        String choiceStr = input.nextLine();
        int roleChoice;
        try {
            roleChoice = Integer.parseInt(choiceStr);
        } catch (Exception e) {
            System.out.println("Please enter a valid number (1-4).");
            continue;
        }

        if (roleChoice == 4) {
            System.out.println("Nawartouna!!");   
            break; 
        }
        
        if (roleChoice < 1 || roleChoice > 3) {
            System.out.println("Invalid choice! Please select 1, 2, or 3 to login, or 4 to exit.");
            continue;
        }

        // Now ask for credentials
        System.out.print("Username: ");
        String user = input.nextLine();
        System.out.print("Password: ");
        String pass = input.nextLine();

        // 2. Perform the Login check
        Users loggedInUser = system.login(user, pass);

        if (loggedInUser != null) {
            // 3. Verify the role matches their choice and show menu
            switch (roleChoice) {
                case 1:
                    if (loggedInUser instanceof Admin) {
                        showAdminMenu((Admin) loggedInUser, system, input);
                    } else {
                        System.out.println("Error: This account is not an Admin.");
                    }
                    break;
                case 2:
                    if (loggedInUser instanceof Doctor) {
                        showDoctorMenu((Doctor) loggedInUser, system, input);
                    } else {
                        System.out.println("Error: This account is not a Doctor.");
                    }
                    break;
                case 3:
                    if (loggedInUser instanceof Patient) {
                        showPatientMenu((Patient) loggedInUser, system, input);
                    } else {
                        System.out.println("Error: This account is not a Patient.");
                    }
                    break;
            }
        } else {
            System.out.println("Invalid username or password. Please try again.");
        }
    }
}
        
           // choice el admin (el big boss)
    public static void showAdminMenu(Admin admin, HospitalSystem system, Scanner input) {
    boolean stay = true;
    while (stay) {
        System.out.println("\n=======================================================");
        System.out.println("          ADMIN PANEL - Welcome, " + admin.getName());
        System.out.println("=======================================================");
        System.out.println(" 1. Add Doctor                2. Register Patient");
        System.out.println(" 3. Assign Patient to Doctor  4. Create Appointment");
        System.out.println(" 5. View All Doctors          6. View All Patients");
        System.out.println(" 7. View All Appointments     8. Search Patient by ID");
        System.out.println(" 9. Search Doctor by ID       10. Generate Reports");
        System.out.println(" 11. Save Data                12. Logout");
        System.out.println("=======================================================");
        System.out.print("Please enter your choice (1-12): ");

        int choice = Integer.parseInt(input.nextLine());
        switch (choice) {
            case 1:
                System.out.println("\n--- Add New Doctor ---");
                System.out.print("Name: "); String dName = input.nextLine();
                System.out.print("Username: "); String dUser = input.nextLine();
                System.out.print("Password: "); String dPass = input.nextLine();
                System.out.print("Phone: "); String dPhone = input.nextLine();
                System.out.print("Specialization: "); String spec = input.nextLine();
                System.out.print("Department: "); String dept = input.nextLine();
                system.addDoctor(dName, dUser, dPass, dPhone, spec, dept);
                break;

            case 2:
                System.out.println("\n--- Register New Patient ---");
                System.out.print("Name: "); String pName = input.nextLine();
                System.out.print("Username: "); String pUser = input.nextLine();
                System.out.print("Password: "); String pPass = input.nextLine();
                System.out.print("Phone: "); String pPhone = input.nextLine();
                System.out.print("Age: "); int age = Integer.parseInt(input.nextLine());
                System.out.print("Gender: "); String gender = input.nextLine();
                system.addPatient(pName, pUser, pPass, pPhone, age, gender);
                break;

            case 3:
                System.out.println("\n--- Assign Patient to Doctor ---");
                System.out.print("Enter Patient ID: "); String patId = input.nextLine();
                System.out.print("Enter Doctor ID: "); String docId = input.nextLine();
                if(system.assignPatientToDoctor(patId, docId)) {
                    System.out.println("Link successful!");
                } else {
                    System.out.println("Error: IDs not found.");
                }
                break;

            case 4:
                System.out.println("\n--- Schedule Appointment ---");
                System.out.print("Patient ID: "); String aPId = input.nextLine();
                System.out.print("Doctor ID: "); String aDId = input.nextLine();
                System.out.print("Date (DD/MM): "); String date = input.nextLine();
                System.out.print("Time (HH:MM): "); String time = input.nextLine();
                system.scheduleAppointment(aPId, aDId, date, time);
                break;

            case 5:
                System.out.println("\n--- Doctor List ---");
                for (Doctor d : system.getAllDoctors()) {
                    System.out.println(d.getId() + " | " + d.getName() + " | " + d.getSpecialization());
                }
                break;

            case 6:
                System.out.println("\n--- Patient List ---");
                for (Patient p : system.getAllPatients()) {
                    System.out.println(p.getId() + " | " + p.getName() + " | Age: " + p.getAge());
                }
                break;

            case 7:
                System.out.println("\n--- Appointment History ---");
                for (Appointment app : system.getAllAppointments()) {
                    System.out.println(app.getAppointmentID() + " | Date: " + app.getDate() + " | Doc: " + app.getDoctorID() + " | Pat: " + app.getPatientID());
                }
                break;

            case 8:
                System.out.print("\nEnter Patient ID to search: ");
                Patient foundP = system.findPatientById(input.nextLine());
                if(foundP != null) System.out.println("Found: " + foundP.getName() + " (Age: " + foundP.getAge() + ")");
                else System.out.println("Patient not found.");
                break;

            case 9:
                System.out.print("\nEnter Doctor ID to search: ");
                Doctor foundD = system.findDoctorById(input.nextLine());
                if(foundD != null) System.out.println("Found: Dr. " + foundD.getName() + " (" + foundD.getSpecialization() + ")");
                else System.out.println("Doctor not found.");
                break;

            case 10:
                System.out.println("\n--- HOSPITAL STATISTICS ---");
                System.out.println("Total Doctors: " + system.getAllDoctors().size());
                System.out.println("Total Patients: " + system.getAllPatients().size());
                System.out.println("Total Appointments: " + system.getAllAppointments().size());
                break;

            case 11:
                System.out.println("\nSaving data to files...");
                FileManager.saveDoctors(system.getAllDoctors());
                FileManager.savePatients(system.getAllPatients());
                FileManager.saveAppointments(system.getAllAppointments());
                System.out.println("Save Complete.");
                break;

            case 12:
                System.out.println("Logging out Admin...");
                stay = false;
                break;

            default:
                System.out.println("Invalid input. Try 1-12.");
        }
    }
}
    
    
        // choice el doc 
public static void showDoctorMenu(Doctor doc, HospitalSystem system, Scanner input) {
    boolean stay = true;
    while (stay) {
        System.out.println("\n=======================================================");
        System.out.println("          DOCTOR PANEL - Dr. " + doc.getName());
        System.out.println("=======================================================");
        System.out.println(" 1. View My Profile        2. View Assigned Patients");
        System.out.println(" 3. View My Appointments   4. Update Appointment Status");
        System.out.println(" 5. Logout");
        System.out.println("=======================================================");
        System.out.print("Choice: ");

        int choice = Integer.parseInt(input.nextLine());
        switch (choice) {
            case 1:
                System.out.println("\n--- My Profile ---");
                System.out.println("ID: " + doc.getId());
                System.out.println("Name: " + doc.getName());
                System.out.println("Username: " + doc.getUsername());
                System.out.println("Phone: " + doc.getPhoneNumber());
                System.out.println("Specialization: " + doc.getSpecialization());
                System.out.println("Department: " + doc.getDepartment());
                break;

            case 2:
                System.out.println("\n--- My Assigned Patients ---");
                if (doc.getAssignedPatients().isEmpty()) {
                    System.out.println("No patients assigned to you yet.");
                } else {
                    for (Patient p : doc.getAssignedPatients()) {
                        System.out.println("- " + p.getId() + " | " + p.getName() + " | Phone: " + p.getPhoneNumber());
                    }
                }
                break;

            case 3:
                System.out.println("\n--- My Appointments ---");
                if (doc.getAppointments().isEmpty()) {
                    System.out.println("Your schedule is currently empty.");
                } else {
                    for (Appointment a : doc.getAppointments()) {
                        System.out.println("AppID: " + a.getAppointmentID() + " | Date: " + a.getDate() + 
                                           " | Time: " + a.getTime() + " | Status: " + a.getStatus());
                    }
                }
                break;

            case 4:
                System.out.println("\n--- Update Appointment Status ---");
                System.out.print("Enter Appointment ID: ");
                String appId = input.nextLine();
                
                // Search for the appointment in the doctor's own list
                Appointment foundApp = null;
                for (Appointment a : doc.getAppointments()) {
                    if (a.getAppointmentID().equals(appId)) {
                        foundApp = a;
                        break;
                    }
                }

                if (foundApp != null) {
                    System.out.print("Enter New Status (Completed/Cancelled/Pending): ");
                    String newStatus = input.nextLine();
                    foundApp.setStatus(newStatus);
                    
                    // Save the change to the file immediately
                    FileManager.saveAppointments(system.getAllAppointments());
                    System.out.println("Status updated successfully!");
                } else {
                    System.out.println("Appointment ID not found in your list.");
                }
                break;

            case 5:
                System.out.println("Logging out Dr. " + doc.getName() + "...");
                stay = false;
                break;

            default:
                System.out.println("Invalid choice. Try 1-5.");
        }
    }
}
    
    
            // choice el patient
  public static void showPatientMenu(Patient pat, HospitalSystem system, Scanner input) {
    boolean stay = true;
    while (stay) {
        System.out.println("\n=======================================================");
        System.out.println("          PATIENT PANEL - Hello, " + pat.getName());
        System.out.println("=======================================================");
        System.out.println(" 1. View My Profile        2. View Assigned Doctor");
        System.out.println(" 3. View My Appointments   4. Book Appointment");
        System.out.println(" 5. Cancel Appointment     6. Logout");
        System.out.println("=======================================================");
        System.out.print("Choice: ");

        int choice = Integer.parseInt(input.nextLine());
        switch (choice) {
            case 1:
                System.out.println("\n--- My Profile ---");
                System.out.println("ID: " + pat.getId());
                System.out.println("Name: " + pat.getName());
                System.out.println("Age: " + pat.getAge());
                System.out.println("Gender: " + pat.getGender());
                System.out.println("Phone: " + pat.getPhoneNumber());
                break;

            case 2:
                System.out.println("\n--- My Assigned Doctor ---");
                if (pat.getAssignedDoctor() != null) {
                    Doctor d = pat.getAssignedDoctor();
                    System.out.println("Doctor: Dr. " + d.getName());
                    System.out.println("Specialization: " + d.getSpecialization());
                    System.out.println("Department: " + d.getDepartment());
                } else {
                    System.out.println("You have not been assigned a doctor yet.");
                }
                break;

            case 3:
                System.out.println("\n--- My Appointments ---");
                if (pat.getAppointments().isEmpty()) {
                    System.out.println("You have no scheduled appointments.");
                } else {
                    for (Appointment a : pat.getAppointments()) {
                        System.out.println("ID: " + a.getAppointmentID() + " | Date: " + a.getDate() + 
                                           " | Time: " + a.getTime() + " | Status: " + a.getStatus());
                    }
                }
                break;

            case 4:
                System.out.println("\n--- Book New Appointment ---");
                // Note: In a patient menu, they usually book with their assigned doctor
                if (pat.getAssignedDoctor() == null) {
                    System.out.println("Error: You must be assigned to a doctor by an Admin first.");
                } else {
                    System.out.print("Enter Date (DD/MM): "); String date = input.nextLine();
                    System.out.print("Enter Time (HH:MM): "); String time = input.nextLine();
                    
                    // Use the HospitalSystem to handle the creation and linking
                    system.scheduleAppointment(pat.getId(), pat.getAssignedDoctor().getId(), date, time);
                    System.out.println("Appointment booked successfully!");
                }
                break;

            case 5:
                System.out.println("\n--- Cancel Appointment ---");
                System.out.print("Enter Appointment ID to cancel: ");
                String appId = input.nextLine();
                
                Appointment toCancel = null;
                for (Appointment a : pat.getAppointments()) {
                    if (a.getAppointmentID().equals(appId)) {
                        toCancel = a;
                        break;
                    }
                }

                if (toCancel != null) {
                    toCancel.setStatus("Cancelled");
                    FileManager.saveAppointments(system.getAllAppointments());
                    System.out.println("Appointment marked as Cancelled.");
                } else {
                    System.out.println("Appointment ID not found in your records.");
                }
                break;

            case 6:
                System.out.println("Logging out " + pat.getName() + "...");
                stay = false;
                break;

            default:
                System.out.println("Invalid choice. Try 1-6.");
        }
    }
}
    
 
    
    
    
}
