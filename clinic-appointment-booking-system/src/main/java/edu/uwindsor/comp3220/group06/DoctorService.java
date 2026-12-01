package edu.uwindsor.comp3220.group06;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 
public class DoctorService {
    private final AppointmentRepository appointments;
    private final PatientRepository patients;
 
    public DoctorService(AppointmentRepository appointments, PatientRepository patients) {
        this.appointments = appointments;
        this.patients = patients;
    }
 
    // the doctor's active appointments on one day
    public List<Appointment> dailySchedule(int doctorId, LocalDate date) {
        List<Appointment> schedule = new ArrayList<>();
        for (Appointment a : appointments.findByDoctorAndDate(doctorId, date)) {
            if (!a.getCancelled()) {
                schedule.add(a);
            }
        }
        return schedule;
    }
 
    // Monday to Friday; pass in the Monday of the week
    public List<Appointment> weeklySchedule(int doctorId, LocalDate monday) {
        List<Appointment> schedule = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            schedule.addAll(dailySchedule(doctorId, monday.plusDays(i)));
        }
        return schedule;
    }
 
    // only allowed if this patient has an active appointment with this doctor
    public Patient patientRecord(int doctorId, String healthRecordID) {
        for (Appointment a : appointments.findByPatient(healthRecordID)) {
            if (a.getDoctorId() == doctorId && !a.getCancelled()) {
                return patients.findById(healthRecordID);
            }
        }
        throw new IllegalArgumentException("This patient has no appointment with you.");
    }
}