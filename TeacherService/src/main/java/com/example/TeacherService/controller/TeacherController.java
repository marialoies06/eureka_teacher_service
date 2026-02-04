package com.example.TeacherService.controller;

import com.example.TeacherService.dtos.TeacherDTO;
import com.example.TeacherService.dtos.TeacherWithStudentsDTO;
import com.example.TeacherService.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping
    public ResponseEntity<List<TeacherDTO>> getAllTeachers() {
        return  ResponseEntity.ok(teacherService.getAllTeachers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherDTO> getTeacherById(@PathVariable Long id){
        return ResponseEntity.ok(teacherService.getTeacherById(id));
    }

    @GetMapping("/{id}/with-students")
    public ResponseEntity<TeacherWithStudentsDTO> getTeacherWithStudents(@PathVariable Long id){
        return ResponseEntity.ok(teacherService.getTeacherWithStudents(id));
    }

    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<TeacherDTO>> getTeacherBySubject(@PathVariable String subject){
        return ResponseEntity.ok(teacherService.getTeachersBySubject(subject));
    }

    @PostMapping
    public ResponseEntity<TeacherDTO> createTeacher(@Valid @RequestBody TeacherDTO teacherDTO){
        TeacherDTO created =  teacherService.createTeacher(teacherDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherDTO> updateTeacher(@PathVariable Long id, @Valid @RequestBody TeacherDTO teacherDTO){
        return ResponseEntity.ok(teacherService.updateTeacher(id, teacherDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  deleteTeacher(@PathVariable Long id){
        teacherService.deleteTeacher(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{teacherId}/students/{studentId}")
    public ResponseEntity<TeacherDTO> assignStudent(@PathVariable Long teacherId, @PathVariable Long studentId){
        return ResponseEntity.ok(teacherService.assignStudentToTeacher(teacherId, studentId));
    }

    @DeleteMapping("/{teacherId}/students/{studentId}")
    public ResponseEntity<TeacherDTO> removeStudent(@PathVariable Long teacherId, @PathVariable Long studentId){
        return ResponseEntity.ok(teacherService.removeStudentFromTeacher(teacherId, studentId));
    }
}
