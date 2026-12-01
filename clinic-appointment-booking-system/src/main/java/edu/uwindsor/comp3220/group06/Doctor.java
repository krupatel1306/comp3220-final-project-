package edu.uwindsor.comp3220.group06;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Doctor {

    // Attributes from UML diagram
    private int doctorId;
    private String doctorName;
    private String specialty;
    private List<Patient> patients;

    

    // Constructor
    public Doctor(int doctorId, String doctorName, String specialty) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialty = specialty;
    }
    
    // Getters and Setters
    public int getDoctorId() { return doctorId;}

    public String getDoctorName() { return doctorName;}

    public String getSpecialty() { return specialty;}

}