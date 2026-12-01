import java.sql.*;
import java.time.*;
import java.util.*;

public class JdbcAppointmentRepository implements AppointmentRepository {

    public Appointment insert(int patientId, int doctorId, TimeSlot slot) {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO appointments(patient_id, doctor_id, slot_date, slot_start) VALUES (?, ?, ?, ?)",
                     Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setString(3, slot.date().toString());
            ps.setString(4, slot.start().toString());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            return new Appointment(keys.getInt(1), patientId, doctorId, slot, false);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void cancel(int appointmentId) {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("UPDATE appointments SET cancelled = 1 WHERE id = ?")) {
            ps.setInt(1, appointmentId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Appointment> findByDoctorAndDate(int doctorId, LocalDate date) {
        return query("SELECT * FROM appointments WHERE doctor_id = ? AND slot_date = ?",
                String.valueOf(doctorId), date.toString());
    }

    public List<Appointment> findByPatient(int patientId) {
        return query("SELECT * FROM appointments WHERE patient_id = ?", String.valueOf(patientId));
    }

    private List<Appointment> query(String sql, String... params) {
        List<Appointment> out = new ArrayList<>();
        try (Connection c = Database.connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) ps.setString(i + 1, params[i]);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                TimeSlot slot = new TimeSlot(LocalDate.parse(rs.getString("slot_date")),
                                             LocalTime.parse(rs.getString("slot_start")));
                out.add(new Appointment(rs.getInt("id"), rs.getInt("patient_id"), rs.getInt("doctor_id"),
                                        slot, rs.getInt("cancelled") == 1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return out;
    }
}