package edu.uwindsor.comp3220.group06;

interface AppointmentRepository {
    public Appointment insert(String healthCardID, TimeSlot slot);
    public void cancel(int aptID);
    public List<Appointment> findByDoctorAndDate(int doctorID, LocalDate date);
    public List<Appointment> findByPatient(String healthCardID);
}