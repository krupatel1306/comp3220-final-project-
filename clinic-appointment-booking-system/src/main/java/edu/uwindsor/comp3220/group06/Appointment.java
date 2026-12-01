package edu.uwindsor.comp3220.group06;
class Appointment {

    int id; 
    int patientId; 
    int doctorId; 
    TimeSlot slot; 
    boolean cancelled;

    //constuctor
    public Appointment(int id,string healthcardId, int doctorId, int timeSlotId, Localdate appointmentDate, String appointmentStatus){
        this.id = id;
        this.healthcardId = healthcardId;
        this.timeSoldId = timeSlotId;
        this.appointmentDate = appointmentDate;
        this.appointmentStatus = appointmentStatus;
}
}

