package com.smartcampus.servlet;

import com.smartcampus.bean.AnnouncementBean;
import com.smartcampus.dao.AnnouncementDAO;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/api/announcements")
public class AnnouncementServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        AnnouncementDAO dao = new AnnouncementDAO();
        List<AnnouncementBean> announcements = dao.getAllAnnouncements();

        PrintWriter out = response.getWriter();
        out.print(gson.toJson(announcements));
        out.flush();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        String postedBy = request.getParameter("postedBy");

        AnnouncementDAO dao = new AnnouncementDAO();
        boolean success = dao.addAnnouncement(title, content, postedBy);

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.print("{\"success\":" + success + "}");
        out.flush();
    }
}