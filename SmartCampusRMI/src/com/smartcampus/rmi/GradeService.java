package com.smartcampus.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface GradeService extends Remote {

    // Get all grades for a student as formatted strings
    List<String> getGrades(int studentId) throws RemoteException;

    // Add a grade record
    boolean addGrade(int studentId, int courseId, double marks,
                     String grade, int semester) throws RemoteException;

    // Calculate CGPA (marks average on 10-point scale)
    double calculateCGPA(int studentId) throws RemoteException;

    // Get student name by ID
    String getStudentName(int studentId) throws RemoteException;
}