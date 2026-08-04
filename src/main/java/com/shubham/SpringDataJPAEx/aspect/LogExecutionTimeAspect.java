package com.shubham.SpringDataJPAEx.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LogExecutionTimeAspect {

    @Around("@annotation(com.shubham.SpringDataJPAEx.LogExecutionTime)")
    public void LogExecutionTimeAdvice(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        proceedingJoinPoint.proceed();
        long endTime=System.currentTimeMillis();
        log.info("Execution Time elapsed in {} , {} ",proceedingJoinPoint.getSignature(),endTime-startTime);
    }
}
