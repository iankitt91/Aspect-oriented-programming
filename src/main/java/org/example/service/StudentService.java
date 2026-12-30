package org.example.service;

import org.example.annotation.CalculateExecutionTime;
import org.example.dto.Student;
import org.example.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService{

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @CalculateExecutionTime(
            warnedAfter = 1500,
            operation = "post student data"
    )
    public String createStudent(Student student){
        studentRepository.save(student);
        //throw new RuntimeException("Exception occured");
        try{
            Thread.sleep(2000);
        }catch (Exception e){

        }
        return "create string returnining";
    }
}
