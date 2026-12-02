package edu.uwindsor.comp3220.group06;

public class ReceptionistService {
    private final PatientRepository patients;
    private final DoctorRepository doctors;

    public ReceptionistService(PatientRepository patients, DoctorRepository doctors) {
        this.patients = patients;
        this.doctors = doctors;
    }

    public void registerPatient(Patient patient) {
        String id = patient.getHealthCardID();
        if (patient.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }
        if (id.isBlank()) {
            throw new IllegalArgumentException("Health card ID is required.");
        }
        if (patients.findById(id) != null) {
            throw new IllegalArgumentException("A patient with this ID already exists.");
        }
        patients.insert(patient);
    }

    public Doctor registerDoctor(String name, String specialty) {
        if (name.isBlank() || specialty.isBlank()) {
            throw new IllegalArgumentException("Doctor name and specialty are required.");
        }
        return doctors.insert(name, specialty);
    }
}