package com.smartcampus.dao;

import com.smartcampus.bean.StudentBean;
import com.smartcampus.bean.CourseBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

	// Register new student
	public boolean registerStudent(StudentBean student) {
		String sql = "INSERT INTO students (name, email, password, roll_number, department, semester) VALUES (?, ?, ?, ?, ?, ?)";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setString(3, student.getPassword()); // In production, hash this!
			ps.setString(4, student.getRollNumber());
			ps.setString(5, student.getDepartment());
			ps.setInt(6, student.getSemester());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// Login validation
	public StudentBean loginStudent(String email, String password) {
		String sql = "SELECT * FROM students WHERE email = ? AND password = ?";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				StudentBean s = new StudentBean();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setRollNumber(rs.getString("roll_number"));
				s.setDepartment(rs.getString("department"));
				s.setSemester(rs.getInt("semester"));
				return s;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	// Get all students
	public List<StudentBean> getAllStudents() {
		List<StudentBean> list = new ArrayList<>();
		String sql = "SELECT * FROM students";
		try (Connection conn = DBConnection.getConnection();
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				StudentBean s = new StudentBean();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setRollNumber(rs.getString("roll_number"));
				s.setDepartment(rs.getString("department"));
				s.setSemester(rs.getInt("semester"));
				list.add(s);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	// Get student by ID
	public StudentBean getStudentById(int id) {
		String sql = "SELECT * FROM students WHERE id = ?";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				StudentBean s = new StudentBean();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setRollNumber(rs.getString("roll_number"));
				s.setDepartment(rs.getString("department"));
				s.setSemester(rs.getInt("semester"));
				return s;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	// Update student
	public boolean updateStudent(StudentBean student) {
		String sql = "UPDATE students SET name=?, department=?, semester=? WHERE id=?";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, student.getName());
			ps.setString(2, student.getDepartment());
			ps.setInt(3, student.getSemester());
			ps.setInt(4, student.getId());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}