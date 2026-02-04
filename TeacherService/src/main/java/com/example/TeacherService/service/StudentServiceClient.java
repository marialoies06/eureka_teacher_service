package com.example.TeacherService.service;

import com.example.TeacherService.dtos.StudentDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceClient {

        private final RestTemplate restTemplate;

    private static final String STUDENT_SERVICE_URL = "http://student-service/api/students";

    public StudentDTO getStudentById(Long id) {
        String url = STUDENT_SERVICE_URL+"/"+id;
        return restTemplate.getForObject(url, StudentDTO.class);
    }

    public List<StudentDTO> getStudentsByIds(List<Long> ids) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromUriString(STUDENT_SERVICE_URL + "/ids");

        ids.forEach(id -> builder.queryParam("id", id));

        ResponseEntity<List<StudentDTO>> response = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<StudentDTO>>() {}
        );

        return response.getBody();
    }

    public List<StudentDTO> getAllStudents(){
        ResponseEntity<List<StudentDTO>> response = restTemplate.exchange(
            STUDENT_SERVICE_URL,
                HttpMethod.GET,
                null,
                new  ParameterizedTypeReference<List<StudentDTO>>(){}
        );
        return response.getBody();
    }

}
