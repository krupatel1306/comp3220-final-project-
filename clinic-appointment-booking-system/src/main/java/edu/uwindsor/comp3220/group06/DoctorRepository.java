package edu.uwindsor.comp3220.group06;

	import java.util.ArrayList;
	import java.util.Collections;
	import java.util.List;
	import java.util.Objects;

	public class DoctorRepository {

	    private final List<Doctor> doctors = new ArrayList<>();

	    @Override
	    public Doctor insert(String name, String specialty) {
	        String cleanName = Objects.requireNonNull(name, "name must not be null").trim();
	        String cleanSpecialty = Objects.requireNonNull(specialty, "specialty must not be null").trim();

	        // Adjust the constructor call/arguments if your Doctor class uses a different constructor
	        Doctor doctor = new Doctor(cleanName, cleanSpecialty);
	        doctors.add(doctor);
	        return doctor;
	    }

	    @Override
	    public List<Doctor> findAll() {
	        return Collections.unmodifiableList(doctors);
	    }
	}

