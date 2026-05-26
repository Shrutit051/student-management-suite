package com.smartcampus.servlet;

import com.smartcampus.bean.AnnouncementBean;
import com.smartcampus.bean.StudentBean;
import com.smartcampus.dao.AnnouncementDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect("login");
            return;
        }

        StudentBean student = (StudentBean) session.getAttribute("student");
        AnnouncementDAO announcementDAO = new AnnouncementDAO();
        List<AnnouncementBean> announcements = announcementDAO.getAllAnnouncements();

        request.setAttribute("student", student);
        request.setAttribute("announcements", announcements);
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}