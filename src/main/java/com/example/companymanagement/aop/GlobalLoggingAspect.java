package com.example.companymanagement.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class GlobalLoggingAspect {

    // 🔥 ALL SERVICES (company + telegram)
    @Pointcut("execution(* com.example..service..*(..)) || execution(* com.example..services..*(..))")
    public void allServiceMethods(){}

    // ================= MAIN LOGIC =================
    @Around("allServiceMethods()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {

        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        Object[] args = joinPoint.getArgs();

        // 🔥 ENTRY LOG
        log.info("Into [{}] [{}] :: Args :: {}", className, methodName, args);

        try {

            Object result = joinPoint.proceed();

            // 🔥 EXIT LOG
            log.info("Exit [{}] [{}]", className, methodName);

            return result;

        } catch (Exception ex) {

            // 🔥 ERROR LOG
            log.error("Error [{}] [{}] :: {}", className, methodName, ex.getMessage(), ex);

            throw ex;
        }
    }
}