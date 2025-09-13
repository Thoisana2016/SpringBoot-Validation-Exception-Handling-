package dev.thoisana.Spring_Validation_Demo.service;

import dev.thoisana.Spring_Validation_Demo.dto.StudentRequestDto;
import dev.thoisana.Spring_Validation_Demo.entity.Student;
import dev.thoisana.Spring_Validation_Demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    public StudentRepository studentRepository;

    public Student createStudent(StudentRequestDto dto){

        Student student = new Student();
        student.setStudentName(dto.getStudentName());
        student.setEmail(dto.getEmail());
        student.setMarks(dto.getMarks());
        student.setMobile(dto.getMobile());

        return studentRepository.save(student);
    }

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

}
