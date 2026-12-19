package com.clinic.clinicmanagementsystemgui;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author meko
 */
public class Admin extends Users {
    
    // hanestakhdem awl constructor el mngher el phone number
    public Admin(String id, String name, String username, String password) {
        super(id, name, username, password);
    }
    //we have to separate the User (the person) from the System (the tool they use).
    
    
//    Shared Data: If you have two Admins, they both need to see the same list of doctors. If you put the addDoctor() method inside the Admin class, each Admin would have their own separate list.  
//
//Separation of Concerns: In Java, it’s best practice for an object (like Admin) to only manage its own data. The HospitalSystem class is the one that manages the overall "database".
    
}
