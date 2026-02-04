package com.example.TeacherService.dtos;

import com.example.TeacherService.model.Teacher;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {
    public TeacherDTO toDTO(Teacher teacher){
        if(teacher==null ) return null;

        TeacherDTO teacherDTO = new TeacherDTO();
        teacherDTO.setId(teacher.getId());
        teacherDTO.setName(teacher.getName());
        teacherDTO.setEmail(teacher.getEmail());
        teacherDTO.setSubject(teacher.getSubject());
        teacherDTO.setExperience(teacher.getExperience());
        teacherDTO.setActive(teacher.isActive());
        return  teacherDTO;
    }

    public Teacher toEntity(TeacherDTO teacherDTO){
        if(teacherDTO == null) return null;
        Teacher teacher = new Teacher();
        teacher.setId(teacherDTO.getId());
        teacher.setName(teacherDTO.getName());
        teacher.setEmail(teacherDTO.getEmail());
        teacher.setSubject(teacherDTO.getSubject());
        teacher.setExperience(teacherDTO.getExperience());
        teacher.setActive(teacherDTO.isActive());
        return teacher;
    }



}
