package edu.uwindsor.comp3220.group06;

import java.util.List;
import java.time.LocalDate;

interface AppointmentRepository {
    Appointment insert(String healthCardID, int doctorId, TimeSlot slot);
    void cancel(int aptID);
    List<Appointment> findByDoctorAndDate(int doctorID, LocalDate date);
    List<Appointment> findByPatient(String healthCardID);
}