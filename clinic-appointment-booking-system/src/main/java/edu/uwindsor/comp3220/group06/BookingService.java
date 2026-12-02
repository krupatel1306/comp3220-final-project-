package edu.uwindsor.comp3220.group06;

import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

class BookingService {
    private static final LocalTime FIRST_SLOT = LocalTime.of(8, 0);
    private static final int SLOTS_PER_DAY = 16;
    private AppointmentRepository appointments;
    private List<BookingRule> rules;

    // ctor
    public BookingService(AppointmentRepository appointments, List<BookingRule> rules) {
        this.appointments = appointments;
        this.rules = List.copyOf(rules);
    }

    public Appointment bookAppointment(String healthCardID, int doctorID, TimeSlot slot) {
        for (BookingRule rule : rules) {
            rule.check(slot);
        }
        return appointments.insert(healthCardID, doctorID, slot);
    }

    public void cancelAppointment(int appointmentID) {
        appointments.cancel(appointmentID);
    }

    public List<TimeSlot> getOpenSlots(int doctorID, LocalDate date) {
        List<TimeSlot> full = new ArrayList<>(); 

        // get all times that are already booked
        for (Appointment apt : appointments.findByDoctorAndDate(doctorID, date)) {  
            if (!apt.getCancelled()) {       // add if not cancelled
                full.add(apt.getTimeSlot());
            }
        }

        List<TimeSlot> open = new ArrayList<>();
        LocalTime time = FIRST_SLOT; 

        // get all time slots for the day, keep ones that aren't booked yet
        for (int i = 0; i < SLOTS_PER_DAY; i++) {
            TimeSlot slot = new TimeSlot(date, time);   
            if (!full.contains(slot)) { 
                open.add(slot);
            }
            time = time.plusMinutes(30);    // increment by 30 min
        }
    
        return open;        
    }

    public List<Appointment> getPatientAppointments(String healthCardID) {
        return appointments.findByPatient(healthCardID);
    }
}