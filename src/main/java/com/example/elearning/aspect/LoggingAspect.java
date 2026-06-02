package com.example.elearning.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class LoggingAspect {

    // Công cụ Audit Log: Chặn bắt mọi Exception bị ném ra từ tầng Service
    @AfterThrowing(pointcut = "execution(* com.example.elearning.service.*.*(..))", throwing = "ex")
    public void logExceptionToConsole(JoinPoint joinPoint, Exception ex) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        
        System.err.println("================ AUDIT LOG NỘI BỘ ================");
        System.err.println("Thời gian: " + LocalDateTime.now());
        System.err.println("Vị trí lỗi: " + className + "." + methodName);
        System.err.println("Nội dung lỗi: " + ex.getMessage());
        System.err.println("Chi tiết StackTrace:");
        
        // Ghi bí mật toàn bộ StackTrace ra màn hình console (hoặc file) để Dev debug
        ex.printStackTrace(System.err);
        System.err.println("==================================================");
    }
}
