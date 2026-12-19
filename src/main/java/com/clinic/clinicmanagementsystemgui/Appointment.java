package com.clinic.clinicmanagementsystemgui;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author meko
 */
public class Appointment {
    
    private String appointmentID;
    private String patientID;
    private String doctorID;
    private String date;
    private String time;
    private String status;
    
    public Appointment(String appointmentID, String patientID, String doctorID, String date, String time) {
        this.appointmentID = appointmentID;
        this.patientID = patientID;
        this.doctorID = doctorID;
        this.date = date;
        this.time = time;
        this.status = "Confirmed";  // akeed ay appointment htnb2a Confirmed fel awl
}

    // Setter
    public void setStatus(String status) { // Law patient 3ayz y cancle el appointment, aw habena n2ool en heya completed
        this.status = status;
    }

    // Getters

    public String getAppointmentID() {
        return appointmentID;
    }

    public String getPatientID() {
        return patientID;
    }

    public String getDoctorID() {
        return doctorID;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getStatus() {
        return status;
    }
    


}