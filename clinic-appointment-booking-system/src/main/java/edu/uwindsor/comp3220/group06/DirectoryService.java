package edu.uwindsor.comp3220.group06;

import java.util.ArrayList;
import java.util.List;

public class DirectoryService {
    private final PatientRepository patients;
    private final DoctorRepository doctors;

    public DirectoryService(PatientRepository patients, DoctorRepository doctors) {
        this.patients = patients;
        this.doctors = doctors;
    }

    public List<Patient> patients() {
        return patients.findAll();
    }

    public List<Doctor> doctors() {
        return doctors.findAll();
    }

    // for "browse doctors by specialty"
    public List<Doctor> doctorsBySpecialty(String specialty) {
        List<Doctor> matches = new ArrayList<>();
        for (Doctor d : doctors.findAll()) {
            if (d.getSpecialty().equalsIgnoreCase(specialty)) {
                matches.add(d);
            }
        }
        return matches;
    }
}