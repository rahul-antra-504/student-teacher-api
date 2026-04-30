package com.homework.student_teacher_api.controller;

import com.homework.student_teacher_api.entity.Student;
import com.homework.student_teacher_api.entity.Teacher;
import com.homework.student_teacher_api.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        return ResponseEntity.ok(studentService.createStudent(student));
    }

    @PostMapping("/{studentId}/teachers/{teacherId}")
    public ResponseEntity<Void> assignTeacherToStudent(
            @PathVariable Long studentId,
            @PathVariable Long teacherId) {

        studentService.assignTeacherToStudent(studentId, teacherId);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        return ResponseEntity.ok(studentService.updateStudent(id, studentDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{studentId}/teachers")
    public ResponseEntity<List<Teacher>> getTeachersByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(studentService.getTeachersByStudentId(studentId));
    }
}