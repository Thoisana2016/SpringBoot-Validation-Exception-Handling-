package dev.thoisana.Spring_Validation_Demo.controller;

import dev.thoisana.Spring_Validation_Demo.dto.StudentRequestDto;
import dev.thoisana.Spring_Validation_Demo.entity.Student;
import dev.thoisana.Spring_Validation_Demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public Student createStudent(@RequestBody @Valid StudentRequestDto dto){
         return studentService.createStudent(dto);
    }

    @GetMapping("/all")
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }

}
