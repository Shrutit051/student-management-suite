<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SmartCampus - Student Planner</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #0f172a; color: #fff; }
        .hero { min-height: 100vh; display: flex; flex-direction: column; align-items: center; justify-content: center; }
        h1 { font-size: 3rem; color: #6366f1; margin-bottom: 1rem; }
        p { font-size: 1.2rem; color: #94a3b8; margin-bottom: 2rem; }
        .btn { padding: 12px 32px; border-radius: 8px; font-size: 1rem; cursor: pointer; text-decoration: none; margin: 0 8px; }
        .btn-primary { background: #6366f1; color: white; border: none; }
        .btn-secondary { background: transparent; color: #6366f1; border: 2px solid #6366f1; }
        .btn:hover { opacity: 0.85; }
    </style>
</head>
<body>
    <div class="hero">
        <h1>🎓 SmartCampus</h1>
        <p>Your AI-powered student planner for a smarter college life</p>
        <div>
            <a href="login" class="btn btn-primary">Login</a>
            <a href="register" class="btn btn-secondary">Register</a>
        </div>
    </div>
</body>
</html>