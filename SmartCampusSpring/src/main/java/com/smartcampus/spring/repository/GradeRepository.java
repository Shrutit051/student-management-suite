package com.smartcampus.spring.repository;

import com.smartcampus.spring.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Integer> {
    List<Grade> findByStudentId(int studentId);
    List<Grade> findByStudentIdAndSemester(int studentId, int semester);
}