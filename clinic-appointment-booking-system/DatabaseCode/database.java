package edu.uwindsor.comp3220.group06;
import java.sql.*;

class Database {
    private static final String URL = "jdbc:sqlite:clinic.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Call once at startup, before anything else
    public static void init() {
        try (Connection c = connect(); Statement s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS patients ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "name TEXT NOT NULL, "
                    + "health_record TEXT NOT NULL DEFAULT '')");
            s.execute("CREATE TABLE IF NOT EXISTS doctors ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "name TEXT NOT NULL, "
                    + "specialty TEXT NOT NULL)");
            s.execute("CREATE TABLE IF NOT EXISTS appointments ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "patient_id INTEGER NOT NULL, "
                    + "doctor_id INTEGER NOT NULL, "
                    + "slot_date TEXT NOT NULL, "
                    + "slot_start TEXT NOT NULL, "
                    + "cancelled INTEGER NOT NULL DEFAULT 0)");
            s.execute("CREATE TABLE IF NOT EXISTS accounts ("
                    + "user_id INTEGER NOT NULL, "
                    + "role TEXT NOT NULL, "
                    + "salt BLOB NOT NULL, "
                    + "password_hash BLOB NOT NULL, "
                    + "PRIMARY KEY (user_id, role))");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}