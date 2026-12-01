package edu.uwindsor.comp3220.group06;

public interface DoctorRepository {
	private final List<Doctor> doctors = new ArrayList<>();

    public Doctor insert(String name, String specialty);
    
    public List<Doctor> findAll();
    
}
