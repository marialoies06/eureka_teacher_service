package com.example.TeacherService.service;

import com.example.TeacherService.dtos.StudentDTO;
import com.example.TeacherService.dtos.TeacherDTO;
import com.example.TeacherService.dtos.TeacherMapper;
import com.example.TeacherService.dtos.TeacherWithStudentsDTO;
import com.example.TeacherService.exception.ResourceNotFoundException;
import com.example.TeacherService.model.Teacher;
import com.example.TeacherService.model.TeacherStudent;
import com.example.TeacherService.repository.TeacherRepository;
import com.example.TeacherService.repository.TeacherStudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final TeacherStudentRepository teacherStudentRepository;
    private final TeacherMapper teacherMapper;
    private final StudentServiceClient studentServiceClient;

    public List<TeacherDTO> getAllTeachers(){
        return teacherRepository
                .findAll()
                .stream()
                .map(teacherMapper::toDTO)
                .collect(Collectors.toList());
    }

    public TeacherDTO getTeacherById(Long id){
        Teacher teacher = teacherRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Teacher is not found with id:"+id));

        TeacherDTO teacherDTO = teacherMapper.toDTO(teacher);

        //Get Student ID's
        List<Long> studentIds = teacherStudentRepository
                .findByTeacherId(id)
                .stream()
                .map(TeacherStudent::getStudentId)
                .collect(Collectors.toList());
        teacherDTO.setStudentIds(studentIds);
        return teacherDTO;
    }

    public TeacherWithStudentsDTO getTeacherWithStudents(Long id){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Teacher is not found with id:"+id));

        //Get student IDs
        List<Long> studentIds = teacherStudentRepository.findByTeacherId(id)
                .stream()
                .map(TeacherStudent::getStudentId)
                .collect(Collectors.toList());

        //call student service via RestTemplate
        List<StudentDTO> students = studentIds.isEmpty() ?
                List.of() : studentServiceClient.getStudentsByIds(studentIds);

        TeacherWithStudentsDTO dto = new TeacherWithStudentsDTO();
        dto.setTeacherId(teacher.getId());
        dto.setName(teacher.getName());
        dto.setEmail(teacher.getEmail());
        dto.setSubject(teacher.getSubject());
        dto.setStudents(students);
        return dto;
    }

    public TeacherDTO createTeacher(TeacherDTO teacherDTO){
        Teacher teacher = teacherMapper.toEntity(teacherDTO);
        Teacher savedTeacher = teacherRepository.save(teacher);

        //Save teacher-student relationships
        if(teacherDTO.getStudentIds() != null && !teacherDTO.getStudentIds().isEmpty()){
            for(Long studentId : teacherDTO.getStudentIds()){
                TeacherStudent ts = new TeacherStudent();
                ts.setTeacherId(savedTeacher.getId()); // ✅ Use savedTeacher.getId()
                ts.setStudentId(studentId);
                teacherStudentRepository.save(ts);
            }
        }
        return getTeacherById(savedTeacher.getId());
    }

    public TeacherDTO updateTeacher(Long id, TeacherDTO teacherDTO){
        Teacher existingTeacher = teacherRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Teacher is not found with id:"+id));

        // ✅ Update the ENTITY
        existingTeacher.setName(teacherDTO.getName());
        existingTeacher.setEmail(teacherDTO.getEmail());
        existingTeacher.setSubject(teacherDTO.getSubject());
        existingTeacher.setExperience(teacherDTO.getExperience());
        existingTeacher.setActive(teacherDTO.isActive());

        teacherRepository.save(existingTeacher);

        // Update student relationships
        teacherStudentRepository.deleteByTeacherId(id);

        if(teacherDTO.getStudentIds() != null && !teacherDTO.getStudentIds().isEmpty()){
            for(Long studentId : teacherDTO.getStudentIds()){
                TeacherStudent ts = new TeacherStudent();
                ts.setTeacherId(id);
                ts.setStudentId(studentId);
                teacherStudentRepository.save(ts);
            }
        }
        return getTeacherById(id);
    }

    public void deleteTeacher(Long id){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Teacher is not found with id:"+id));
        teacherStudentRepository.deleteByTeacherId(id);
        teacherRepository.delete(teacher);
    }

    public TeacherDTO assignStudentToTeacher(Long teacherId, Long studentId){
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(()->new ResourceNotFoundException("Teacher is not found with id:"+teacherId));

        //Verify student exists by calling student service
        studentServiceClient.getStudentById(studentId);

        TeacherStudent ts = new TeacherStudent();
        ts.setTeacherId(teacherId);
        ts.setStudentId(studentId);
        teacherStudentRepository.save(ts);
        return getTeacherById(teacherId);
    }

    public TeacherDTO removeStudentFromTeacher(Long teacherId, Long studentId){
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(()->new ResourceNotFoundException("Teacher is not found with id:"+teacherId));
        teacherStudentRepository.deleteByTeacherIdAndStudentId(teacherId, studentId);
        return getTeacherById(teacherId);
    }

    public List<TeacherDTO> getTeachersBySubject(String subject){
        return teacherRepository.findBySubject(subject).stream()
                .map(teacherMapper::toDTO)
                .collect(Collectors.toList());
    }
}