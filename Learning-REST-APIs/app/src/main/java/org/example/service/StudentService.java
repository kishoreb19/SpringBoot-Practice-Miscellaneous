package org.example.service;

import org.example.dto.AddStudentDtoRequest;
import org.example.dto.StudentDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface StudentService {
    List<StudentDto> getStudents();

    StudentDto getStudentById(Long id);

    AddStudentDtoRequest createNewStudent(AddStudentDtoRequest addStudentDtoRequest);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentDtoRequest addStudentDtoRequest);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}