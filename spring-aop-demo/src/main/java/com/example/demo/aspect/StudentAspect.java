package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class StudentAspect {
	@Before("execution(* com.example.demo.service.*.*(..))")
	public void logBefore(JoinPoint joinPoint) {
		System.out.println("Befor Login "+joinPoint.getSignature());
	}
	@After("execution(* com.example.demo.*.*.*(..))")
	public void logAfter(JoinPoint joinPoint) {
		System.out.println("After Login "+joinPoint.getSignature());
	}
	@Around("execution(* com.example.demo.service.StudentService.*(..))")
	public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
		System.out.println("Around Login Before "+joinPoint.getSignature());
		Object result = joinPoint.proceed();
		System.out.println("Around Login After "+joinPoint.getSignature());
		return result;
	}
}
