package com.smartcampus.bean;

import java.io.Serializable;

public class CourseBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String courseName;
    private String courseCode;
    private String department;
    private int credits;

    public CourseBean() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
}