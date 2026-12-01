package edu.uwindsor.comp3220.group06;

public interface DoctorRepository {

    Doctor insert(String name, String specialty);
    
    List<Doctor> findAll();
    
}
