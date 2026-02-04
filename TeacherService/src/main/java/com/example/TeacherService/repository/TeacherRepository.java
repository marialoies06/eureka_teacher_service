package com.example.TeacherService.repository;

import com.example.TeacherService.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher,Long> {

    Optional<Teacher> findByEmail(String email);

    List<Teacher> findBySubject(String subject);

    List<Teacher> findByActive(Boolean active);
}
