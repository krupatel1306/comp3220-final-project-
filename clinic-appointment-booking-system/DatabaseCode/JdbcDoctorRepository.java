import java.sql.*;
import java.util.*;

public class JdbcDoctorRepository implements DoctorRepository {

    public Doctor insert(String name, String specialty) {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO doctors(name, specialty) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, specialty);
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            return new Doctor(keys.getInt(1), name, specialty);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Doctor> findAll() {
        List<Doctor> out = new ArrayList<>();
        try (Connection c = Database.connect();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM doctors")) {
            while (rs.next()) {
                out.add(new Doctor(rs.getInt("id"), rs.getString("name"), rs.getString("specialty")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return out;
    }
}