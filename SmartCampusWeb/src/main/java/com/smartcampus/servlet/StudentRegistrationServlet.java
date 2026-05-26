package com.smartcampus.servlet;

import com.smartcampus.bean.StudentBean;
import com.smartcampus.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class StudentRegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String rollNumber = request.getParameter("rollNumber");
        String department = request.getParameter("department");
        int semester = Integer.parseInt(request.getParameter("semester"));

        StudentBean student = new StudentBean();
        student.setName(name);
        student.setEmail(email);
        student.setPassword(password);
        student.setRollNumber(rollNumber);
        student.setDepartment(department);
        student.setSemester(semester);

        StudentDAO dao = new StudentDAO();
        boolean success = dao.registerStudent(student);

        if (success) {
            request.setAttribute("message", "Registration successful! Please login.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Registration failed. Email may already exist.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}