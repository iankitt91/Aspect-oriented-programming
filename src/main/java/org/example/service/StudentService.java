package org.example.service;

import org.example.dto.Student;
import org.example.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService{

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public String createStudent(Student student){
        studentRepository.save(student);
        //throw new RuntimeException("Exception occured");
        return "create string returnining";
    }
}
