package com.smartcampus.spring.controller;

import com.smartcampus.spring.entity.Grade;
import com.smartcampus.spring.entity.Student;
import com.smartcampus.spring.entity.Course;
import com.smartcampus.spring.repository.GradeRepository;
import com.smartcampus.spring.repository.StudentRepository;
import com.smartcampus.spring.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/grades")
@CrossOrigin(origins = "*")
public class GradeController {

    @Autowired
    private GradeRepository gradeRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // GET all grades for a student
    @GetMapping("/{studentId}")
    public List<Grade> getGradesByStudent(@PathVariable int studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    // GET grades filtered by semester
    @GetMapping("/{studentId}/semester/{semester}")
    public List<Grade> getGradesBySemester(@PathVariable int studentId,
                                            @PathVariable int semester) {
        return gradeRepository.findByStudentIdAndSemester(studentId, semester);
    }

    // POST add grade — accepts { studentId, courseId, marks, grade, semester }
    @PostMapping
    public ResponseEntity<?> addGrade(@RequestBody Map<String, Object> body) {
        int studentId = (int) body.get("studentId");
        int courseId  = (int) body.get("courseId");
        double marks  = Double.parseDouble(body.get("marks").toString());
        String gradeVal = (String) body.get("grade");
        int semester  = (int) body.get("semester");

        Optional<Student> student = studentRepository.findById(studentId);
        Optional<Course>  course  = courseRepository.findById(courseId);

        if (student.isEmpty() || course.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid student or course ID");
        }

        Grade g = new Grade();
        g.setStudent(student.get());
        g.setCourse(course.get());
        g.setMarks(marks);
        g.setGrade(gradeVal);
        g.setSemester(semester);

        return ResponseEntity.ok(gradeRepository.save(g));
    }

    // DELETE grade
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGrade(@PathVariable int id) {
        if (!gradeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        gradeRepository.deleteById(id);
        return ResponseEntity.ok("Grade deleted");
    }
}