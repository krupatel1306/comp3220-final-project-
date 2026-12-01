import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DoctorService {
	
	public List<Appointment> dailySchedule(String doctorId, LocalDate date) {
	    if (date == null) {
	        throw new IllegalArgumentException("Date cannot be null.");
	    }
	    if (doctorId == null || doctorId.isBlank()) {
	        throw new IllegalArgumentException("Doctor ID cannot be null or blank.");
	    }

	    int parsedDoctorId;
	    try {
	        parsedDoctorId = Integer.parseInt(doctorId.trim());
	    } catch (NumberFormatException e) {
	        throw new IllegalArgumentException("Doctor ID must be a valid integer: " + doctorId, e);
	    }

	    return AppointmentRepository.findByDoctorAndDate(parsedDoctorId, date);
	}

//   public List<Appointment> dailySchedule(String doctorId, LocalDate date){
//	   if(date == null) {
//		   throw new IllegalArgumentException("Date cannot be null.");
//	   }
//	   
//	   List<Appointment> dailyAppointments = new ArrayList<>();
//		   for (Appointment appointment : AppointmentRepository.findAll()) {
//			   if(appointment.getDoctorId() == doctorId && date.equals(appointment.getDate())) {
//				   dailyAppointments.add(appointment);
//			   }
//		   }
//		   return dailyAppointments;
//	}
   
   
   public List<Appointment> weeklySchedule(String doctorId, LocalDate monday){
	   if (monday == null) {
		   throw new IllegalArgumentException("Monday date cannot be null.");
	   }
	   
	   LocalDate weekEndExclusive = monday.plusDays(7);
	   List<Appointment> weeklyAppointments = new ArrayList<>();
	   
	   for (Appointment appointment : AppointmentRepository.findAll()) {
		   LocalDate appointmentDate = appointment.getDate();
		   if(appointment.getDoctorId() == doctorId
			   && appointmentDate != null
			   && !appointmentDate.isBefore(monday)
			   && appointmentDate.isBefore(weekEndExclusive)) {
			 weeklyAppointments.add(appointment);  
		   }
	   }
	   return weeklyAppointments;
   }
	
   public Patient patientRecord(String doctorId, String patientId) {
	   if (DoctorRepository != null && !hasDoctor(doctorId)) {
		   throw new IllegalArgumentException("Doctor not found with id: " + doctorId);
	   }
	   
	   for (Patient patient : PatientRepository.findAll()) {
		   if(patient.getHealthCardID() == patientId) {
			   return patient;
		   }
	   }
	   return null;
   }
   
 }

