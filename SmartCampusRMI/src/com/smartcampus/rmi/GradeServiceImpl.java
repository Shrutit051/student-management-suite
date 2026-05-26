package com.smartcampus.rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GradeServiceImpl extends UnicastRemoteObject implements GradeService {

    private static final long serialVersionUID = 1L;

    private static final String DB_URL  = "jdbc:mysql://localhost:3306/smartcampus_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "MySQL@123";

    public GradeServiceImpl() throws RemoteException {
        super();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL Driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            throw new RemoteException("MySQL Driver not found: " + e.getMessage());
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    @Override
    public List<String> getGrades(int studentId) throws RemoteException {
        List<String> grades = new ArrayList<>();
        String sql = "SELECT c.course_name, c.course_code, g.marks, g.grade, g.semester " +
                     "FROM grades g " +
                     "JOIN courses c ON g.course_id = c.id " +
                     "WHERE g.student_id = ? " +
                     "ORDER BY g.semester, c.course_name";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                grades.add(String.format(
                    "%-30s (%s) | Marks: %5.1f | Grade: %-2s | Semester: %d",
                    rs.getString("course_name"),
                    rs.getString("course_code"),
                    rs.getDouble("marks"),
                    rs.getString("grade"),
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            throw new RemoteException("Database error in getGrades: " + e.getMessage());
        }
        return grades;
    }

    @Override
    public boolean addGrade(int studentId, int courseId, double marks,
                            String grade, int semester) throws RemoteException {
        String sql = "INSERT INTO grades (student_id, course_id, marks, grade, semester) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setDouble(3, marks);
            ps.setString(4, grade);
            ps.setInt(5, semester);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            throw new RemoteException("Database error in addGrade: " + e.getMessage());
        }
    }

    @Override
    public double calculateCGPA(int studentId) throws RemoteException {
        String sql = "SELECT AVG(marks) AS avg_marks FROM grades WHERE student_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                double avg = rs.getDouble("avg_marks");
                if (rs.wasNull()) return 0.0;
                // Convert percentage marks to 10-point CGPA scale
                double cgpa = avg / 10.0;
                return Math.round(cgpa * 100.0) / 100.0;
            }
        } catch (SQLException e) {
            throw new RemoteException("Database error in calculateCGPA: " + e.getMessage());
        }
        return 0.0;
    }

    @Override
    public String getStudentName(int studentId) throws RemoteException {
        String sql = "SELECT name FROM students WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("name");
            }
        } catch (SQLException e) {
            throw new RemoteException("Database error in getStudentName: " + e.getMessage());
        }
        return "Unknown Student";
    }
}