package edu.uwindsor.comp3220.group06;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Doctor {

    // Attributes from UML diagram
    private String doctorId;
    private String doctorName;
    private String specialty;
    private List<Patient> patients;

    

    // Constructor
    public Doctor(String doctorId, String doctorName, String specialty) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialty = specialty;
    }
    
    // Getters and Setters
    public String getDoctorId() { return doctorId;}

    public String getDoctorName() { return doctorName;}

    public String getSpecialty() { return specialty;}

}