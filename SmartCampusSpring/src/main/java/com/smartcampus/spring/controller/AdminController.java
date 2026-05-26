package com.smartcampus.spring.controller;

import com.smartcampus.spring.entity.Student;
import com.smartcampus.spring.entity.Announcement;
import com.smartcampus.spring.repository.StudentRepository;
import com.smartcampus.spring.repository.CourseRepository;
import com.smartcampus.spring.repository.AnnouncementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private AnnouncementRepository announcementRepository;

    @GetMapping
    public String adminDashboard(Model model) {
        List<Student> students = studentRepository.findAll();
        model.addAttribute("students", students);
        model.addAttribute("totalStudents", students.size());
        model.addAttribute("totalCourses", courseRepository.count());
        model.addAttribute("totalAnnouncements", announcementRepository.count());
        return "admin";
    }

    // Add announcement from admin form
    @PostMapping("/announcement")
    public String addAnnouncement(@RequestParam String title,
                                   @RequestParam String content,
                                   @RequestParam String postedBy) {
        Announcement a = new Announcement();
        a.setTitle(title);
        a.setContent(content);
        a.setPostedBy(postedBy);
        a.setActive(true);
        announcementRepository.save(a);
        return "redirect:/admin";
    }
}