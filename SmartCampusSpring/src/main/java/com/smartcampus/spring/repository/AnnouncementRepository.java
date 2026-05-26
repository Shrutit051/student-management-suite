package com.smartcampus.spring.repository;

import com.smartcampus.spring.entity.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Integer> {
    List<Announcement> findByIsActiveTrueOrderByPostedAtDesc();
}