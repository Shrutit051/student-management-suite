<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - SmartCampus</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #0f172a; color: #fff; display: flex; align-items: center; justify-content: center; min-height: 100vh; }
        .card { background: #1e293b; padding: 2rem; border-radius: 12px; width: 400px; }
        h2 { color: #6366f1; margin-bottom: 1.5rem; }
        label { display: block; margin-bottom: 0.3rem; color: #94a3b8; font-size: 0.9rem; }
        input, select { width: 100%; padding: 10px; border: 1px solid #334155; background: #0f172a; color: #fff; border-radius: 6px; margin-bottom: 1rem; font-size: 0.95rem; }
        button { width: 100%; padding: 12px; background: #6366f1; color: white; border: none; border-radius: 6px; font-size: 1rem; cursor: pointer; }
        .error { color: #f87171; margin-bottom: 1rem; }
        .success { color: #4ade80; margin-bottom: 1rem; }
        a { color: #6366f1; }
        p { margin-top: 1rem; color: #64748b; }
    </style>
</head>
<body>
    <div class="card">
        <h2>Create Account</h2>

        <%-- JSP Bean usage (Group A requirement) --%>
        <jsp:useBean id="studentBean" class="com.smartcampus.bean.StudentBean" scope="request"/>

        <% if(request.getAttribute("error") != null) { %>
            <div class="error"><%= request.getAttribute("error") %></div>
        <% } %>
        <% if(request.getAttribute("message") != null) { %>
            <div class="success"><%= request.getAttribute("message") %></div>
        <% } %>

        <form action="register" method="POST">
            <label>Full Name</label>
            <input type="text" name="name" placeholder="Enter your full name" required>

            <label>Email</label>
            <input type="email" name="email" placeholder="your@college.edu" required>

            <label>Password</label>
            <input type="password" name="password" placeholder="Create a password" required>

            <label>Roll Number</label>
            <input type="text" name="rollNumber" placeholder="e.g. CS2021001" required>

            <label>Department</label>
            <select name="department">
                <option>Computer Science</option>
                <option>Information Technology</option>
                <option>Electronics</option>
                <option>Mechanical</option>
            </select>

            <label>Semester</label>
            <select name="semester">
                <option value="1">Semester 1</option>
                <option value="2">Semester 2</option>
                <option value="3">Semester 3</option>
                <option value="4">Semester 4</option>
                <option value="5">Semester 5</option>
                <option value="6">Semester 6</option>
            </select>

            <button type="submit">Register</button>
        </form>
        <p>Already have an account? <a href="login">Login here</a></p>
    </div>
</body>
</html>