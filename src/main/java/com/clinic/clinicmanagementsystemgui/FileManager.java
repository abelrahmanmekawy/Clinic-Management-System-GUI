package com.clinic.clinicmanagementsystemgui;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author husse
 */
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    // 1. File Names (The physical text files on the computer)
    private static final String ADMIN_FILE = "admins.txt";
    private static final String DOCTOR_FILE = "doctors.txt";
    private static final String PATIENT_FILE = "patients.txt";
    private static final String APPOINTMENT_FILE = "appointments.txt";

    // ==========================================
    // PHASE 2.1: SAVING METHODS (RAM -> DISK)
    // ==========================================

    public static void saveAdmins(ArrayList<Admin> admins) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ADMIN_FILE))) {
            for (Admin a : admins) {
                writer.println(a.getId() + "," + a.getName() + "," + a.getUsername() + "," + a.getPassword());
            }
        } catch (IOException e) { System.out.println("Save Error: " + e.getMessage()); }
    }
    

    public static void saveDoctors(ArrayList<Doctor> doctors) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DOCTOR_FILE))) {
            for (Doctor d : doctors) {
                writer.println(d.getId() + "," + d.getName() + "," + d.getUsername() + "," + 
                               d.getPassword() + "," + d.getPhoneNumber() + "," + 
                               d.getSpecialization() + "," + d.getDepartment());
            }
        } catch (IOException e) { System.out.println("Save Error: " + e.getMessage()); }
    }
    
    

    public static void savePatients(ArrayList<Patient> patients) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PATIENT_FILE))) {
            for (Patient p : patients) {
                String docId = (p.getAssignedDoctor() != null) ? p.getAssignedDoctor().getId() : "null";        // Since a Patient has a Doctor object inside them, we can't save the whole doctor.
                writer.println(p.getId() + "," + p.getName() + "," + p.getUsername() + "," +                    // We only save the Doctor's ID. If they don't have a doctor yet, we save the word "null".
                               p.getPassword() + "," + p.getPhoneNumber() + "," + 
                               p.getAge() + "," + p.getGender() + "," + docId);
            }
        } catch (IOException e) { System.out.println("Save Error: " + e.getMessage()); }
    }
    
    

    public static void saveAppointments(ArrayList<Appointment> appointments) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(APPOINTMENT_FILE))) {
            for (Appointment app : appointments) {
                writer.println(app.getAppointmentID() + "," + app.getPatientID() + "," + 
                               app.getDoctorID() + "," + app.getDate() + "," + 
                               app.getTime() + "," + app.getStatus());
            }
        } catch (IOException e) { System.out.println("Save Error: " + e.getMessage()); }
    }

    // ==========================================
    // PHASE 2.2: LOADING METHODS (DISK -> RAM)
    // ==========================================

    public static ArrayList<Doctor> loadDoctors() {
        ArrayList<Doctor> list = new ArrayList<>();
        File file = new File(DOCTOR_FILE);
        if (!file.exists()) return list;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String[] data = reader.nextLine().split(",");
                list.add(new Doctor(data[0], data[1], data[2], data[3], data[4], data[5], data[6]));
            }
        } catch (Exception e) { System.out.println("Load Error: " + e.getMessage()); }
        return list;
    }
    
    

    public static ArrayList<Admin> loadAdmins() {
        ArrayList<Admin> list = new ArrayList<>();
        File file = new File(ADMIN_FILE);
        if (!file.exists()) return list;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String[] data = reader.nextLine().split(",");
                list.add(new Admin(data[0], data[1], data[2], data[3]));
            }
        } catch (Exception e) { System.out.println("Load Error: " + e.getMessage()); }
        return list;
    }
    

    // Note: Patient and Appointment loading is slightly more complex 
    // because they need to link to Doctor objects. 
    // We will finalize those once the HospitalSystem logic is ready!
    // Notice all methods start with public static. This means you don't have to create a new FileManager() object. You can just type FileManager.saveDoctors(...) from anywhere in your code. It works like a built-in tool.

public static ArrayList<Patient> loadPatients(ArrayList<Doctor> allDoctors) {
    ArrayList<Patient> list = new ArrayList<>();
    File file = new File(PATIENT_FILE);
    if (!file.exists()) return list;

    try (Scanner reader = new Scanner(file)) {
        while (reader.hasNextLine()) {
            String[] data = reader.nextLine().split(",");
            
            // 1. Create the Patient object (Converting age from String to int)
            // Order: age, gender, id, name, user, pass, phone
            int age = Integer.parseInt(data[5]);
            Patient p = new Patient(age, data[6], data[0], data[1], data[2], data[3], data[4]);

            // 2. The Linking Logic: Find the doctor by the ID stored in data[7]
            String docId = data[7];
            if (!docId.equals("null")) {
                for (Doctor d : allDoctors) {
                    if (d.getId().equals(docId)) {
                        p.setAssignedDoctor(d);         // Link Patient -> Doctor
                        d.getAssignedPatients().add(p); // Link Doctor -> Patient (Sync!)
                        break;
                    }
                }
            }
            list.add(p);
        }
    } catch (Exception e) { System.out.println("Patient Load Error: " + e.getMessage()); }
    return list;
}
    
    
    
    
    public static ArrayList<Appointment> loadAppointments(ArrayList<Patient> allPatients, ArrayList<Doctor> allDoctors) {
    ArrayList<Appointment> list = new ArrayList<>();
    File file = new File(APPOINTMENT_FILE);
    if (!file.exists()) return list;

    try (Scanner reader = new Scanner(file)) {
        while (reader.hasNextLine()) {
            String[] data = reader.nextLine().split(",");
            
            // data order: appID, pID, dID, date, time, status
            Appointment app = new Appointment(data[0], data[1], data[2], data[3], data[4]);
            app.setStatus(data[5]);

            // Link to the Patient's personal schedule
            for (Patient p : allPatients) {
                if (p.getId().equals(data[1])) {
                    p.getAppointments().add(app);
                    break;
                }
            }

            // Link to the Doctor's personal schedule
            for (Doctor d : allDoctors) {
                if (d.getId().equals(data[2])) {
                    d.getAppointments().add(app);
                    break;
                }
            }

            list.add(app);
        }
    } catch (Exception e) { System.out.println("Appointment Load Error: " + e.getMessage()); }
    return list;
}


}
