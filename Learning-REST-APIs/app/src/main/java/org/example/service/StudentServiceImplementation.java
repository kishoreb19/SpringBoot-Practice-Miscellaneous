package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddStudentDtoRequest;
import org.example.dto.StudentDto;
import org.example.entity.Student;
import org.example.repository.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImplementation implements StudentService{

    //studentRepository is initialised by injecting a bean from JpaRepository by Ioc Container.
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtos = students.stream().
                map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail()))
                .toList();
        return studentDtos;
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow();
        System.out.println("I'm Converting");
        //Converts Student into StudentDto
        //StudentDto should have both @AllArgsConstructor & @NoArgsConstructor
        StudentDto studentDto = modelMapper.map(student, StudentDto.class);
        return studentDto;
    }

    @Override
    public AddStudentDtoRequest createNewStudent(AddStudentDtoRequest addStudentDtoRequest) {
        Student newStudent = modelMapper.map(addStudentDtoRequest,Student.class);
        Student addedStudent = studentRepository.save(newStudent);

        return modelMapper.map(addedStudent,AddStudentDtoRequest.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
        }else{
            throw new IllegalArgumentException("Id not found");
        }
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentDtoRequest addStudentDtoRequest) {
        //Find the student, if not found throw exception
        Student student = studentRepository.findById(id).orElseThrow(() -> {
            throw new IllegalArgumentException("Id not found!");
        });

        //Copying details from addStudentRequest object to student object
        modelMapper.map(addStudentDtoRequest,student);

        student = studentRepository.save(student);

        StudentDto updatedStudentDto = modelMapper.map(student,StudentDto.class);

        return updatedStudentDto;
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(() -> {
            throw new IllegalArgumentException("Id not found!");
        });

        updates.forEach((field,value) -> {
            switch (field){
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid field");
            }
        });
        studentRepository.save(student);
        return modelMapper.map(student,StudentDto.class);
    }
}