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

    // Supporting schedule/appointment list for weekly & daily schedule methods
    private List<Appointment> appointments;

    // Constructor
    public Doctor(String doctorId, String doctorName, String specialty) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialty = specialty;
        this.patients = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }

   

    // Getters and Setters
    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void setPatients(List<Patient> patients) {
        this.patients = patients;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }
}