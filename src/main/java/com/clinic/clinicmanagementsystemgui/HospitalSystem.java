package com.clinic.clinicmanagementsystemgui;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author husse
 */
import java.util.ArrayList;

public class HospitalSystem {
    
    // These are the "Master Lists" where all your data will live while the program is running
    private ArrayList<Admin> allAdmins;
    private ArrayList<Doctor> allDoctors;
    private ArrayList<Patient> allPatients;
    private ArrayList<Appointment> allAppointments;
    
    
   public HospitalSystem() {
    // 1. Load the independent people first
    this.allAdmins = FileManager.loadAdmins();
    this.allDoctors = FileManager.loadDoctors();
    
    // 2. Load Patients and pass in the Doctors so they can be linked (they need the doctor list to link)
    this.allPatients = FileManager.loadPatients(allDoctors);
    
    // 3. Load Appointments and pass in both lists for full linking (they need both lists to link)
    this.allAppointments = FileManager.loadAppointments(allPatients, allDoctors);
}
    

    // Getter
    // These allow the Main Menu to access the lists to display them to the user.
    public ArrayList<Admin> getAllAdmins() { 
        return allAdmins;
    }
    
    public ArrayList<Doctor> getAllDoctors() {
        return allDoctors;
    }

    // These are getters that let other parts of your program (like the Menu) see the lists.
    public ArrayList<Patient> getAllPatients() {
        return allPatients;
    }
    
    
    public ArrayList<Appointment> getAllAppointments() {
        return allAppointments;
    }
    
    
    public Doctor findDoctorById(String id) {
        for (Doctor d : allDoctors) {               // Helper to find a Doctor by their ID
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null;    // feino
    }

    
    public Patient findPatientById(String id) {
        for (Patient p : allPatients) {           // Takes an ID String and searches the list.
            if (p.getId().equals(id)) {          //  It returns the actual Object if found, or null if not.
                return p;
            }
        }
        return null;
    }

    public Admin findAdminById(String id) {
    for (Admin a : allAdmins) {
        if (a.getId().equals(id)) return a;
    }
    return null;
}
    
    
    // ==========================================
    // 1. AUTO-ID GENERATION (Helper Methods)
    // ==========================================

    private String generatePatientId() {
        return "P" + (allPatients.size() + 1);  // Creates an ID like P1, P2, P3 based on list size
    }

    private String generateDoctorId() {
        return "D" + (allDoctors.size() + 1);    //Looks at the current list size and creates a brand-new ID (e.g., if there are 5 patients, it makes "P6").
    }

    private String generateAppointmentId() {
        return "A" + (allAppointments.size() + 1);
    }

    // ==========================================
    // 2. REGISTRATION METHODS (The "Action" Methods)
    // ==========================================

    public void addDoctor(String name, String user, String pass, String phone, String spec, String dept) {
        String id = generateDoctorId();
        Doctor newDoc = new Doctor(id, name, user, pass, phone, spec, dept);    // Creates a new Doctor object, adds them to the master list, 
        allDoctors.add(newDoc);                                                
        
        // SAVE immediately so we don't lose data
        FileManager.saveDoctors(allDoctors);
        System.out.println("Doctor added successfully with ID: " + id);         // and saves them to the .txt file.
    }

    public void addPatient(String name, String user, String pass, String phone, int age, String gender) {
        String id = generatePatientId();
        // Notice: We don't ask for Doctor or Appointments here the constructor handles it.
        Patient newPatient = new Patient(age, gender, id, name, user, pass, phone); //Creates a new Patient object, adds them to the master list,
        allPatients.add(newPatient);
        
        FileManager.savePatients(allPatients);
        System.out.println("Patient added successfully with ID: " + id);            // and saves them to the .txt file.
    }

    // ==========================================
    // 3. BUSINESS LOGIC (Connecting Objects)
    // ==========================================

    // Link a Patient to a Doctor
    public boolean assignPatientToDoctor(String pId, String dId) {
        Patient p = findPatientById(pId);       //Takes a Patient and a Doctor and "links" them together in the system's memory.
        Doctor d = findDoctorById(dId);

        if (p != null && d != null) {
            p.setAssignedDoctor(d);           // Tell Patient who their Doctor is
            d.getAssignedPatients().add(p);   // Add Patient to Doctor's list
            
            FileManager.savePatients(allPatients); // Save the new link to the file
            return true;
        }
        return false; // Someone wasn't found
    }

    // Create a new Appointment record
    public void scheduleAppointment(String pId, String dId, String date, String time) {
        String appId = generateAppointmentId();                                 // Creates a new meeting record and adds it to the master list
        Appointment newApp = new Appointment(appId, pId, dId, date, time);     // and the specific schedules of the doctor and patient.
        
        allAppointments.add(newApp);
        
        // Also add this appointment to the specific Patient and Doctor lists in RAM
        Patient p = findPatientById(pId);
        Doctor d = findDoctorById(dId);
        if (p != null) p.getAppointments().add(newApp);
        if (d != null) d.getAppointments().add(newApp);

        FileManager.saveAppointments(allAppointments);
    }
    
    
// Login System
public Users login(String username, String password) {
    // 1. Check the Admin list
    for (Admin a : allAdmins) {
        if (a.getUsername().equals(username) && a.getPassword().equals(password)) {
            System.out.println("Login Successful! Welcome, Admin " + a.getName());
            return a; 
        }
    }

    // 2. Check the Doctor list
    for (Doctor d : allDoctors) {
        if (d.getUsername().equals(username) && d.getPassword().equals(password)) {
            System.out.println("Login Successful! Welcome, Dr. " + d.getName());
            return d;
        }
    }

    // 3. Check the Patient list
    for (Patient p : allPatients) {
        if (p.getUsername().equals(username) && p.getPassword().equals(password)) {
            System.out.println("Login Successful! Welcome, " + p.getName());
            return p;
        }
    }

    // 4. If we finish all loops and found nothing
    System.out.println("Error: Invalid username or password.");
    return null; 
}


}
   