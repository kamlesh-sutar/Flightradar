package com.raw.ProjectA.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Around("execution(* com.raw.ProjectA.service.*.*(..))")
    public void logMethodExecution(ProceedingJoinPoint jointPoint) throws Throwable {

        long start = System.currentTimeMillis();
        jointPoint.proceed();
        long executionTime = System.currentTimeMillis() - start;

        System.out.println("Method " + jointPoint.getSignature() + " executed in " + executionTime + "ms");
    }
}
