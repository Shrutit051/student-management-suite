package com.smartcampus.spring.controller;

import com.smartcampus.spring.entity.Announcement;
import com.smartcampus.spring.repository.AnnouncementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/announcements")
@CrossOrigin(origins = "*")
public class AnnouncementController {

    @Autowired
    private AnnouncementRepository announcementRepository;

    @GetMapping
    public List<Announcement> getActiveAnnouncements() {
        return announcementRepository.findByIsActiveTrueOrderByPostedAtDesc();
    }

    @PostMapping
    public Announcement addAnnouncement(@RequestBody Announcement announcement) {
        return announcementRepository.save(announcement);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAnnouncement(@PathVariable int id) {
        announcementRepository.deleteById(id);
        return ResponseEntity.ok("Announcement deleted");
    }
}