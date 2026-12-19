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

public class Patient extends Users {
    
    private int age;
    private String gender;
    
    private Doctor assignedDoctor;                     // We still set these here, but now we aren't asking for them as inputs
    private ArrayList<Appointment> appointments;

    public Patient(int age, String gender, String id, String name, String username, String password, String phoneNumber) {
        super(id, name, username, password, phoneNumber);
        
        this.age = age;
        this.gender = gender;
        this.assignedDoctor = null; // Starts as null until an Admin assigns one
        this.appointments = new ArrayList<>(); // Initialize to avoid errors
        
       // If you put assignedDoctor in the constructor, you would be forced to choose a doctor the very second you create the patient
       // By setting it to null, you allow the patient to exist first, and then assign the doctor later using your setAssignedDoctor() method.
       
       // By using this you are creating an empty place. It is ready to hold appointments whenever the patient decides to book one later.
    }
    
    //Setters
    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAssignedDoctor(Doctor assignedDoctor) {
        this.assignedDoctor = assignedDoctor;
    }
    
// Getters
    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public Doctor getAssignedDoctor() {
        return assignedDoctor;
    }
    
    public ArrayList<Appointment> getAppointments() {
        return appointments; 
    }
    
    
    
    
    
    
}
