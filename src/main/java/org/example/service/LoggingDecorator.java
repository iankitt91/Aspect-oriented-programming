package org.example.service;

import org.example.dto.Student;
import org.example.util.LoggingServiceUtil;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class LoggingDecorator implements StudentService{

    private StudentServiceImpl studentServiceImpl;

    public LoggingDecorator(StudentServiceImpl studentServiceImpl){
        this.studentServiceImpl = studentServiceImpl;
    }


    @Override
    public void createStudent(Student student) {
        //logging related logic
        LoggingServiceUtil.logStart("StudentServiceImpl",
                "createStudent");


        studentServiceImpl.createStudent(student);


        LoggingServiceUtil.logEnd("StudentServiceImpl",
                "createStudent");

    }
}
