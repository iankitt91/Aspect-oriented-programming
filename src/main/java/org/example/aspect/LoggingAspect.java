package org.example.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(String org.example.service.StudentService.createStudent(org.example.dto.Student))")
//    public void logBeforeMethod(JoinPoint joinPoint) {
//
//        //read only
//        //Object[] arr = joinPoint.getArgs();
//        //System.out.println("Argument: " + arr);
//
//        System.out.println("Log Before: Student before log");
//    }
//
//    @AfterReturning(
//            value = "execution(String org.example.service.StudentService.createStudent(org.example.dto.Student))",
//            returning = "result"
//    )
//    public void logAfterReturningMethod(String result) {
//        System.out.println("Log AfterReturning: Student after returning log");
//        System.out.println("String returned: " + result);
//    }

//    @AfterThrowing(
//            value = "execution(String org.example.service.StudentService.createStudent(org.example.dto.Student))",
//            throwing = "exception"
//    )
//    public void logAfterThrowingMethod(Throwable exception) {
//        System.out.println("Log AfterThrowing: Student after throwing log an Exception Occurred");
//        System.out.println("Exception type: " + exception.getClass().getName());
//        System.out.println("Exception Message: " + exception.getMessage());
//    }

//    @After("execution(String org.example.service.StudentService.createStudent(org.example.dto.Student))")
//    public void logAfterMethod() {
//        System.out.println("Log After: Student after log");
//    }

    @Around("execution(String org.example.service.StudentService.createStudent(org.example.dto.Student))")
    public String logAroundMethod(ProceedingJoinPoint jointPoint) throws Throwable {
        System.out.println("Log Around: Before target method");

        try{
            String s = (String) jointPoint.proceed();
            System.out.println("Executing target method");
            return s;
        }catch(Exception e){
            System.out.println("Execution failed: " + e.getMessage());
            throw e;
        }finally {
            System.out.println("Log Around: After target method");
        }
    }

}
