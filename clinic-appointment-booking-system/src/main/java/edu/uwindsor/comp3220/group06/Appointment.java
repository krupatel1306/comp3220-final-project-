package edu.uwindsor.comp3220.group06;
class Appointment {

    private int id; 
    private int patientId; 
    private int doctorId; 
    private int timeSlot; 
    private boolean cancelled;
    private LocalDate appointmentDate;
    private String appointmentStatus;

    //constuctor
    public Appointment(int id,String healthcardId, int doctorId, int timeSlotId, Localdate appointmentDate, String appointmentStatus){
        this.id = id;
        this.healthcardId = healthcardId;
        this.timeSoldId = timeSlotId;
        this.appointmentDate = appointmentDate;
        this.appointmentStatus = appointmentStatus;
    }
}

