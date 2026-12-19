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
public class Doctor extends Users {
    //A doctor is a user but with extra details 
        
    // el extra details
    private String specialization;
    private String department;
    
    // lists hold the doctor's data
    private ArrayList<Patient> assignedPatients;
    private ArrayList<Appointment> appointments;

    // Constructor
    public Doctor(String id, String name, String username, String password, String phoneNumber, String specialization, String department) {
        super(id, name, username, password, phoneNumber);
        
        this.specialization = specialization;
        this.department = department;
        
        // Initialize the lists so they aren't 'null'
        this.assignedPatients = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }
    
    
    

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    
    
    

    public String getSpecialization() {
        return specialization;
    }

    public String getDepartment() {
        return department;
    }

    
    // These allow the system to see the doctor's lists
    public ArrayList<Patient> getAssignedPatients() {
        return assignedPatients;
    }
    
    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }
    
    
    
  //  Fixed vs Dynamic: A normal array has a fixed size that you cannot change after you create it. An ArrayList grows and shrinks automatically as you add or remove items.
    
    
}
