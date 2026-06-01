package com.re.bai01;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    // Pointcut nhắm đến tất cả các phương thức của tất cả các class trong gói service
    @Around("execution(* com.bank.digital.transaction.service.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        // 1. Lấy thời gian bắt đầu
        long startTime = System.currentTimeMillis();

        // 2. Cho phép phương thức gốc (target method) thực thi
        Object result = joinPoint.proceed();

        // 3. Lấy thời gian kết thúc và tính toán thời gian chạy
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        // 4. Lấy tên phương thức và in log theo đúng quy tắc nghiệp vụ
        String methodName = joinPoint.getSignature().getName();
        System.out.println("LOG: " + methodName + " chạy trong " + executionTime + "ms");

        // 5. Trả về kết quả của phương thức gốc
        return result;
    }
}