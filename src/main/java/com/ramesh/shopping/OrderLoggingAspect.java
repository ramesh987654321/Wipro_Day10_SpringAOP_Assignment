package com.ramesh.shopping;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OrderLoggingAspect {

    @Before("execution(* com.ramesh.shopping.OrderService.*(..))")
    public void logBefore(JoinPoint jp) {
        System.out.println("Starting method: " + jp.getSignature().getName() +
                           " with args: " + java.util.Arrays.toString(jp.getArgs()));
    }

    @AfterReturning(pointcut = "execution(* com.ramesh.shopping.OrderService.*(..))", returning = "result")
    public void logAfterSuccess(JoinPoint jp, Object result) {
        System.out.println("Method " + jp.getSignature().getName() + " executed successfully.");
    }

    @AfterThrowing(pointcut = "execution(* com.ramesh.shopping.OrderService.*(..))", throwing = "ex")
    public void logAfterException(JoinPoint jp, Throwable ex) {
        System.out.println("Exception in method: " + jp.getSignature().getName() + ", Error: " + ex.getMessage());
    }

    @After("execution(* com.ramesh.shopping.OrderService.*(..))")
    public void logAfter(JoinPoint jp) {
        System.out.println("Method " + jp.getSignature().getName() + " execution ended.");
    }
}
