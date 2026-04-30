package com.homework.student_teacher_api.service;

import com.homework.student_teacher_api.entity.Student;
import com.homework.student_teacher_api.entity.StudentTeacher;
import com.homework.student_teacher_api.entity.Teacher;
import com.homework.student_teacher_api.exception.ResourceNotFoundException;
import com.homework.student_teacher_api.repository.StudentRepository;
import com.homework.student_teacher_api.repository.StudentTeacherRepository;
import com.homework.student_teacher_api.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentTeacherRepository studentTeacherRepository;
    private final TeacherRepository teacherRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository,
                          StudentTeacherRepository studentTeacherRepository,
                          TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.studentTeacherRepository = studentTeacherRepository;
        this.teacherRepository = teacherRepository;
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public void assignTeacherToStudent(Long studentId, Long teacherId) {
        Student student = studentRepository.findById(studentId).orElseThrow(()-> new ResourceNotFoundException("Student not found with id "+studentId));
        Teacher teacher = teacherRepository.findById(teacherId).orElseThrow(()-> new ResourceNotFoundException("Teacher not found with id "+teacherId));

        StudentTeacher studentTeacher = new StudentTeacher();
        studentTeacher.setStudent(student);
        studentTeacher.setTeacher(teacher);
        studentTeacherRepository.save(studentTeacher);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        existingStudent.setName(studentDetails.getName());
        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    public List<Teacher> getTeachersByStudentId(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found with id: " + studentId);
        }

        List<StudentTeacher> mappingRecords = studentTeacherRepository.findByStudentId(studentId);
        return mappingRecords.stream()
                .map(StudentTeacher::getTeacher)
                .collect(Collectors.toList());
    }
}
