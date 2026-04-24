package com.homework.student_teacher_api.controller;

import com.homework.student_teacher_api.entity.Student;
import com.homework.student_teacher_api.entity.Teacher;
import com.homework.student_teacher_api.entity.StudentTeacher;
import com.homework.student_teacher_api.repository.StudentRepository;
import com.homework.student_teacher_api.repository.StudentTeacherRepository;
import com.homework.student_teacher_api.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
//dummy change for PR Trigger
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentRepository studentRepository;

    private StudentTeacherRepository studentTeacherRepository;

    private TeacherRepository teacherRepository;
    @Autowired
    public StudentController(StudentRepository studentRepository, StudentTeacherRepository studentTeacherRepository, TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.studentTeacherRepository = studentTeacherRepository;
        this.teacherRepository = teacherRepository;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }


    @PostMapping("/{studentId}/teachers/{teacherId}")
    public ResponseEntity<String> assignTeacherToStudent(
            @PathVariable Long studentId,
            @PathVariable Long teacherId) {

        Student student = studentRepository.findById(studentId).orElse(null);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        Teacher teacher = teacherRepository.findById(teacherId).orElse(null);
        if (teacher == null) {
            return ResponseEntity.notFound().build();
        }

        StudentTeacher studentTeacher = new StudentTeacher();
        studentTeacher.setStudent(student);
        studentTeacher.setTeacher(teacher);
        studentTeacherRepository.save(studentTeacher);

        return ResponseEntity.ok("Teacher assigned to Student successfully!");
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        return studentRepository.findById(id).map(existingStudent -> {
            existingStudent.setName(studentDetails.getName());
            return ResponseEntity.ok(studentRepository.save(existingStudent));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{studentId}/teachers")
    public ResponseEntity<List<Teacher>> getTeachersByStudentId(@PathVariable Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            return ResponseEntity.notFound().build();
        }

        List<StudentTeacher> mappingRecords = studentTeacherRepository.findByStudentId(studentId);

        List<Teacher> teachers = mappingRecords.stream()
                .map(StudentTeacher::getTeacher)
                .collect(Collectors.toList());

        return ResponseEntity.ok(teachers);
    }
}
