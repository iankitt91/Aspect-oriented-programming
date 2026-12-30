package org.example.annotation;

import java.lang.annotation.*;


//marker annotation
//@Target(ElementType.METHOD)
//@Retention(RetentionPolicy.RUNTIME)
//@Documented
//public @interface CalculateExecutionTime {
//
//}

//configured annotation
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface CalculateExecutionTime {
    long warnedAfter() default 2000;
    String operation() default "";
}
