package com.smartcampus.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class RMIClient {
    public static void main(String[] args) {
        try {
            System.out.println("Connecting to RMI server...");
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            GradeService gradeService = (GradeService) registry.lookup("GradeService");
            System.out.println("Connected successfully!\n");

            // --- TEST 1: Add grades ---
            System.out.println("--- Adding grades via RMI ---");
            boolean r1 = gradeService.addGrade(1, 1, 88.0, "A", 5);
            boolean r2 = gradeService.addGrade(1, 2, 74.5, "B", 5);
            boolean r3 = gradeService.addGrade(1, 3, 91.0, "O", 5);
            System.out.println("Grade 1 added: " + r1);
            System.out.println("Grade 2 added: " + r2);
            System.out.println("Grade 3 added: " + r3);

            // --- TEST 2: Get student name ---
            System.out.println("\n--- Student Name ---");
            String name = gradeService.getStudentName(1);
            System.out.println("Student: " + name);

            // --- TEST 3: Fetch all grades ---
            System.out.println("\n--- Grades for Student ID 1 ---");
            List<String> grades = gradeService.getGrades(1);
            if (grades.isEmpty()) {
                System.out.println("No grades found.");
            } else {
                for (String g : grades) {
                    System.out.println("  " + g);
                }
            }

            // --- TEST 4: Calculate CGPA ---
            System.out.println("\n--- CGPA Calculation ---");
            double cgpa = gradeService.calculateCGPA(1);
            System.out.println("CGPA for " + name + ": " + cgpa + " / 10.0");

        } catch (Exception e) {
            System.err.println("RMI Client error: " + e.getMessage());
            System.err.println("Make sure RMIServer is running first!");
            e.printStackTrace();
        }
    }
}