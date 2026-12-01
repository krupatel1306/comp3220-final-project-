import java.sql.*;
import java.util.*;

public class JdbcPatientRepository implements PatientRepository {

    public Patient insert(String name) {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO patients(name) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            return new Patient(keys.getInt(1), name, new ArrayList<>());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Patient> findAll() {
        List<Patient> out = new ArrayList<>();
        try (Connection c = Database.connect();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM patients")) {
            while (rs.next()) out.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return out;
    }

    public Patient findById(int patientId) {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM patients WHERE id = ?")) {
            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? map(rs) : null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // health record entries are stored in one text column, separated by newlines
    private Patient map(ResultSet rs) throws SQLException {
        String raw = rs.getString("health_record");
        List<String> record = raw.isEmpty() ? new ArrayList<>() : new ArrayList<>(Arrays.asList(raw.split("\n")));
        return new Patient(rs.getInt("id"), rs.getString("name"), record);
    }
}