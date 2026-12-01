package edu.uwindsor.comp3220.group06;
import java.util.list;

interface AppointmentRepository {
    Appointment insert(String healthCardID, TimeSlot slot);
    void cancel(int aptID);
    List<Appointment> findByDoctorAndDate(int doctorID, LocalDate date);
    List<Appointment> findByPatient(String healthCardID);
}