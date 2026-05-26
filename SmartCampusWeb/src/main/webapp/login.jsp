<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - SmartCampus</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #0f172a; color: #fff; display: flex; align-items: center; justify-content: center; min-height: 100vh; }
        .card { background: #1e293b; padding: 2rem; border-radius: 12px; width: 380px; }
        h2 { color: #6366f1; margin-bottom: 1.5rem; }
        label { display: block; margin-bottom: 0.3rem; color: #94a3b8; font-size: 0.9rem; }
        input { width: 100%; padding: 10px; border: 1px solid #334155; background: #0f172a; color: #fff; border-radius: 6px; margin-bottom: 1rem; }
        button { width: 100%; padding: 12px; background: #6366f1; color: white; border: none; border-radius: 6px; font-size: 1rem; cursor: pointer; }
        .error { color: #f87171; margin-bottom: 1rem; }
        a { color: #6366f1; }
        p { margin-top: 1rem; color: #64748b; }
    </style>
</head>
<body>
    <div class="card">
        <h2>🎓 Student Login</h2>

        <% if(request.getAttribute("error") != null) { %>
            <div class="error"><%= request.getAttribute("error") %></div>
        <% } %>

        <form action="login" method="POST">
            <label>Email</label>
            <input type="email" name="email" placeholder="your@college.edu" required>

            <label>Password</label>
            <input type="password" name="password" placeholder="Your password" required>

            <button type="submit">Login</button>
        </form>
        <p>New student? <a href="register">Register here</a></p>
    </div>
</body>
</html>