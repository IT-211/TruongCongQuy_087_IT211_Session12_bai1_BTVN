package com.bai1.bookmanager.aspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Bước 1: @Before - áp dụng cho tất cả method trong controller
    @Before("execution(* com.bai1.bookmanager.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        logger.info("[AOP - BEFORE CONTROLLER] Executing method: {} with arguments: {}", methodName, args);
    }

    // Bước 2: @AfterReturning - áp dụng cho tất cả method trong service
    @AfterReturning(pointcut = "execution(* com.bai1.bookmanager.service.*.*(..))", returning = "result")
    public void logAfterService(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("[AOP - AFTER RETURNING SERVICE] Method: {} executed successfully. Returned value: {}", methodName, result);
    }

    // Bước 3: @Around - áp dụng cho tất cả method trong controller để đo hiệu năng
    @Around("execution(* com.bai1.bookmanager.controller.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();

        try {
            // Cho phép controller thực thi phương thức chính
            Object result = joinPoint.proceed();

            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            logger.info("[AOP - AROUND CONTROLLER] Method: {} finished execution in {} ms", methodName, executionTime);

            return result;
        } catch (Throwable throwable) {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            logger.error("[AOP - AROUND CONTROLLER] Method: {} failed after {} ms with error: {}", methodName, executionTime, throwable.getMessage());
            throw throwable;
        }
    }
}
