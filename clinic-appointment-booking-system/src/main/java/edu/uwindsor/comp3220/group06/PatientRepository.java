package edu.uwindsor.comp3220.group06;
import java.util.List;

interface PatientRepository {
    Patient insert(String name);
    List<Patient> findAll();
    Patient findById(String patientId);
}