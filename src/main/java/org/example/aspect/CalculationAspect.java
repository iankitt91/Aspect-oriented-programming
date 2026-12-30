package org.example.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.annotation.CalculateExecutionTime;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class CalculationAspect {

//    @Around("@annotation(org.example.annotation.CalculateExecutionTime)") //type matching form - method1
    @Around("@annotation(calculateExecutionTime)") //binding form - method 2
    public Object measureExecutionTime(ProceedingJoinPoint jointPoint, CalculateExecutionTime calculateExecutionTime) throws Throwable {
        long startTime = System.currentTimeMillis();

        try{
            return jointPoint.proceed();
        }finally {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            String operation = calculateExecutionTime.operation();
            if(operation.isBlank()){
                operation = jointPoint.getSignature().getName();
            }

            long warningThreshold = calculateExecutionTime.warnedAfter();
            if(duration > warningThreshold){
                System.out.println("Slow operation alert: taking longer duration than expected");
            }

            System.out.println("Time taken by " + operation + " : " + duration);

        }
    }
}
