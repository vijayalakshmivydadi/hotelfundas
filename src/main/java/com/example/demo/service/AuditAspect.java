package com.example.demo.service;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    @Around("@annotation(Audit)")
    public Object auditExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable{
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        String methodName = joinPoint.getSignature().toShortString();

        System.out.println("AUDIT :: "+methodName + " executed in "+ (end-start) + " ms");

        return result;
    }
}
