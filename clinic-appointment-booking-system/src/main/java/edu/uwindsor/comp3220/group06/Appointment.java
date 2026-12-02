package edu.uwindsor.comp3220.group06;

public class Appointment {

    private int id; 
    private String healthCardId; 
    private int doctorId; 
    private TimeSlot timeSlot; 
    private boolean isCancelled;

    // new booking
    public Appointment(int id, String healthCardId, int doctorId, TimeSlot timeSlot){
        this.id = id;
        this.healthCardId = healthCardId;
        this.doctorId = doctorId;
        this.timeSlot = timeSlot;
        this.isCancelled = false;
    }

    // load from database
    public Appointment(int id, String healthCardId, int doctorId, TimeSlot timeSlot, boolean isCancelled) {
        this.id = id;
        this.healthCardId = healthCardId;
        this.doctorId = doctorId;
        this.timeSlot = timeSlot;
        this.isCancelled = isCancelled;
    }

    // getters (all needed by patient, admin and/or doctors)
    public int getID() { return id; }
    public String getHealthCardID() { return healthCardId; }
    public int getDoctorId() { return doctorId; }
    public TimeSlot getTimeSlot() { return timeSlot; }
    public boolean getCancelled() { return isCancelled; }
}

