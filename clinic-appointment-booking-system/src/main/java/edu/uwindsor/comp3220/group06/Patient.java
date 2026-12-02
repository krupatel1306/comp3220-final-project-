package edu.uwindsor.comp3220.group06;

import java.util.List;
import java.time.LocalDate;

//patient class to store patient information
public class Patient {
	private String name;
	private LocalDate DOB;
	private String healthCardID;
	private String phoneNumber;
	private String address;
	private String email;
	private List<String> healthRecord;

	//constructor
	public Patient(String name, LocalDate DOB, String healthCardID, String phoneNumber, String address,
				   String email, List<String> healthRecord) {
		this.name = name;
		this.DOB = DOB;
		this.healthCardID = healthCardID;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.email = email;
		this.healthRecord = healthRecord;	
	}

	//Getters
	public String getName(){ return name; }
	public LocalDate getDOB(){ return DOB; }
	public String getHealthCardID(){ return healthCardID; }
	public String getPhoneNumber(){ return phoneNumber; }
	public String getAddress(){ return address; }
	public String getEmail(){ return email; }
	public List<String> getHealthRecord() { return healthRecord; }
	
	@Override
	public String toString() {
		return "Patient Information:"
				+ "\nName: " + name; 
				// "\nDOB: " + DOB +
				// "\nHealthCardID: " + healthCardID  + 
				// "\nPhone #: " + phoneNumber + 
				// "\nAddress: " + address + "\nEmail: " + email;
	}
}
		
	
	
	
	


