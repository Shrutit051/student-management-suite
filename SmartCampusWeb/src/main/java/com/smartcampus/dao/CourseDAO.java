package com.smartcampus.dao;

import com.smartcampus.bean.CourseBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public List<CourseBean> getAllCourses() {
        List<CourseBean> list = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                CourseBean c = new CourseBean();
                c.setId(rs.getInt("id"));
                c.setCourseName(rs.getString("course_name"));
                c.setCourseCode(rs.getString("course_code"));
                c.setDepartment(rs.getString("department"));
                c.setCredits(rs.getInt("credits"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public CourseBean getCourseById(int id) {
        String sql = "SELECT * FROM courses WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                CourseBean c = new CourseBean();
                c.setId(rs.getInt("id"));
                c.setCourseName(rs.getString("course_name"));
                c.setCourseCode(rs.getString("course_code"));
                c.setDepartment(rs.getString("department"));
                c.setCredits(rs.getInt("credits"));
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addCourse(CourseBean course) {
        String sql = "INSERT INTO courses (course_name, course_code, department, credits) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getCourseCode());
            ps.setString(3, course.getDepartment());
            ps.setInt(4, course.getCredits());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}