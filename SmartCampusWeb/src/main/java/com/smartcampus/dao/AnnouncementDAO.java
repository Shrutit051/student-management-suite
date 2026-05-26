package com.smartcampus.dao;

import com.smartcampus.bean.AnnouncementBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnnouncementDAO {

    public List<AnnouncementBean> getAllAnnouncements() {
        List<AnnouncementBean> list = new ArrayList<>();
        String sql = "SELECT * FROM announcements WHERE is_active = TRUE ORDER BY posted_at DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                AnnouncementBean a = new AnnouncementBean();
                a.setId(rs.getInt("id"));
                a.setTitle(rs.getString("title"));
                a.setContent(rs.getString("content"));
                a.setPostedBy(rs.getString("posted_by"));
                a.setPostedAt(rs.getTimestamp("posted_at"));
                list.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addAnnouncement(String title, String content, String postedBy) {
        String sql = "INSERT INTO announcements (title, content, posted_by) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, content);
            ps.setString(3, postedBy);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}