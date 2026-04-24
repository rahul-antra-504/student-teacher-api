package com.homework.student_teacher_api.repository;

import com.homework.student_teacher_api.entity.StudentTeacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentTeacherRepository extends JpaRepository<StudentTeacher, Long> {
    List<StudentTeacher> findByStudentId(Long studentId);
}
