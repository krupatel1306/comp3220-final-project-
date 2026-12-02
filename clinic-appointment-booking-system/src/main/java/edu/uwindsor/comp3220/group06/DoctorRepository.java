package edu.uwindsor.comp3220.group06;

import java.util.List;

public interface DoctorRepository {

    Doctor insert(String name, String specialty);
    
    List<Doctor> findAll();
    
}
