package org.example.util;


public class LoggingServiceUtil {

    public static void logStart(String className,String methodName){
        System.out.println("Executing log -> " + className + " : " + methodName );
    }

    public static void logEnd(String className,String methodName){
        System.out.println("Finishing log -> " + className + " : " + methodName );
    }
}
