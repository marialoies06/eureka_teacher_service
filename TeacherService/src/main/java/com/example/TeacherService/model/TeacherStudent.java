package com.example.TeacherService.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Entity
@Table(name="teacher_students")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherStudent {

    @jakarta.persistence.Id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private  Long teacherId;

    @Column(nullable = false)
    private  Long studentId;

}
