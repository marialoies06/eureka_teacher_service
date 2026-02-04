package com.example.TeacherService.repository;

import com.example.TeacherService.model.TeacherStudent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherStudentRepository extends JpaRepository<TeacherStudent,Long> {

    List<TeacherStudent> findByTeacherId(Long teacherId);

    List<TeacherStudent> findByStudentId(Long studentId);

    void deleteByTeacherIdAndStudentId(Long teacherId, Long studentId);

    void deleteByTeacherId(Long teacherId);
}
