package edu.uwindsor.comp3220.group06;

	import java.util.ArrayList;
	import java.util.Collections;
	import java.util.List;
	import java.util.Objects;

	public class DoctorRepository {

	    private final List<Doctor> doctors = new ArrayList<>();

	    @Override
	    public Doctor insert(String name, String specialty);

	    @Override
	    public List<Doctor> findAll();
	}

