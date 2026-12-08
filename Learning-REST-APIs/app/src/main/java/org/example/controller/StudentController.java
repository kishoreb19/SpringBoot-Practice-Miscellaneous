package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.AddStudentDtoRequest;
import org.example.dto.StudentDto;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    //GET Request
    @GetMapping
    public ResponseEntity<List<StudentDto>> getStudent(){
        return ResponseEntity.status(HttpStatus.OK)
                        .body(studentService.getStudents());
        //or ResponseEntity.ok(studentService.getStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable() Long id){
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    //POST Request
    @PostMapping
    public ResponseEntity<AddStudentDtoRequest> creatNewStudent(@RequestBody @Valid AddStudentDtoRequest addStudentDtoRequest){
        //@Valid here means the body we're getting should be valid as described in AddStudentDtoRequest class
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createNewStudent(addStudentDtoRequest));
    }

    //DELETE Request
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id){
        studentService.deleteStudentById(id);
        //No need to return anything
        return ResponseEntity.noContent().build();
    }

    //PUT Request
    //When you want to update the whole Student Object
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody @Valid AddStudentDtoRequest addStudentDtoRequest){
        return ResponseEntity.status(HttpStatus.OK)
                .body(studentService.updateStudent(id,addStudentDtoRequest));
    }

    //PATCH Request
    //When you want to update a particular field/fields in Student Object
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.status(HttpStatus.OK)
                .body(studentService.updatePartialStudent(id,updates));
    }
}