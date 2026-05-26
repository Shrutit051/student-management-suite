<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.smartcampus.bean.StudentBean, com.smartcampus.bean.AnnouncementBean, java.util.List" %>
<%
    StudentBean student = (StudentBean) request.getAttribute("student");
    if (student == null) { response.sendRedirect("login"); return; }
    List<AnnouncementBean> announcements = (List<AnnouncementBean>) request.getAttribute("announcements");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - SmartCampus</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #0f172a; color: #fff; }
        .header { background: #1e293b; padding: 1rem 2rem; display: flex; justify-content: space-between; align-items: center; }
        .header h1 { color: #6366f1; font-size: 1.5rem; }
        .nav a { color: #94a3b8; text-decoration: none; margin-left: 1.5rem; }
        .nav a:hover { color: #6366f1; }
        .container { max-width: 1200px; margin: 2rem auto; padding: 0 1rem; display: grid; grid-template-columns: 2fr 1fr; gap: 1.5rem; }
        .card { background: #1e293b; border-radius: 12px; padding: 1.5rem; }
        h2 { color: #e2e8f0; margin-bottom: 1rem; font-size: 1.1rem; }
        .welcome { background: linear-gradient(135deg, #6366f1, #8b5cf6); border-radius: 12px; padding: 2rem; margin-bottom: 1.5rem; grid-column: 1 / -1; }
        .announcement { border-left: 3px solid #6366f1; padding: 0.75rem 1rem; margin-bottom: 0.75rem; background: #0f172a; border-radius: 0 8px 8px 0; }
        .announcement h3 { font-size: 0.95rem; color: #e2e8f0; }
        .announcement p { font-size: 0.85rem; color: #64748b; margin-top: 0.25rem; }
        .announcement small { font-size: 0.75rem; color: #475569; }
        .btn { display: inline-block; padding: 8px 16px; background: #6366f1; color: white; border-radius: 6px; text-decoration: none; font-size: 0.9rem; margin-top: 1rem; }
        #liveNotif { padding: 0.5rem; background: #0f172a; border-radius: 6px; font-size: 0.85rem; color: #4ade80; }
    </style>
</head>
<body>
    <div class="header">
        <h1>🎓 SmartCampus</h1>
        <div class="nav">
            <a href="dashboard">Dashboard</a>
            <a href="chat.jsp">Study Chat</a>
            <a href="http://localhost:8081">Admin Portal</a>
            <a href="login">Logout</a>
        </div>
    </div>

    <div class="container">
        <!-- Welcome Card -->
        <div class="welcome">
            <h2 style="color:white; font-size:1.4rem;">Welcome back, <%= student.getName() %>! 👋</h2>
            <p style="color:#c7d2fe; margin-top:0.5rem;">
                <%= student.getDepartment() %> | Semester <%= student.getSemester() %> | Roll: <%= student.getRollNumber() %>
            </p>
        </div>

        <!-- Announcements (from DB via Servlet) -->
        <div class="card">
            <h2>📢 Announcements</h2>
            <% if(announcements != null && !announcements.isEmpty()) {
                for(AnnouncementBean a : announcements) { %>
                <div class="announcement">
                    <h3><%= a.getTitle() %></h3>
                    <p><%= a.getContent() %></p>
                    <small>Posted by <%= a.getPostedBy() %></small>
                </div>
            <% } } else { %>
                <p style="color:#64748b;">No announcements yet.</p>
            <% } %>

            <!-- AJAX Live Refresh (XMLHttpRequest - Group C) -->
            <div id="liveNotif" style="display:none;"></div>
            <a href="#" class="btn" onclick="checkNewAnnouncements()">Refresh Announcements</a>
        </div>

        <!-- Quick Info -->
        <div>
            <div class="card" style="margin-bottom:1rem;">
                <h2>⚡ Quick Actions</h2>
                <a href="chat.jsp" class="btn" style="display:block; margin-bottom:0.5rem;">Join Study Group Chat</a>
                <a href="http://localhost:8081/api/grades/<%= student.getId() %>" class="btn" style="display:block;">View My Grades</a>
            </div>
            <div class="card">
                <h2>📊 My Profile</h2>
                <p style="color:#94a3b8; font-size:0.9rem;">Name: <%= student.getName() %></p>
                <p style="color:#94a3b8; font-size:0.9rem; margin-top:0.5rem;">Email: <%= student.getEmail() %></p>
                <p style="color:#94a3b8; font-size:0.9rem; margin-top:0.5rem;">Department: <%= student.getDepartment() %></p>
            </div>
        </div>
    </div>

    <!-- AJAX with XMLHttpRequest (Group C - AJAX + XML requirement) -->
    <script>
        function checkNewAnnouncements() {
            var xhr = new XMLHttpRequest();
            xhr.open("GET", "api/announcements", true);
            xhr.onreadystatechange = function() {
                if (xhr.readyState === 4 && xhr.status === 200) {
                    var data = JSON.parse(xhr.responseText);
                    var notif = document.getElementById("liveNotif");
                    notif.style.display = "block";
                    notif.textContent = "✓ Loaded " + data.length + " announcements. Last: " + (data[0] ? data[0].title : "none");
                }
            };
            xhr.send();
        }
    </script>
</body>
</html>