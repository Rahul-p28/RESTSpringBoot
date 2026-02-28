package org.spring.rest.demo.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect// to day it is aspect
public class LoggingAspect {
    private final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    // returnType,className,method name(args) this is how it needs to be mentioned
    @Before("execution(* org.spring.rest.demo.service.JobService.getAllJob(..))")// whenever the method is called we want to run this method(* means it is checking for all the method)
    public  void LogMethod(JoinPoint jp){
        log.info("Method called:"+jp.getSignature().getName());
    }
    @After("execution(* org.spring.rest.demo.service.JobService.getAllJob(..)) || execution(* org.spring.rest.demo.service.JobService.updateJob(..))")// whenever the method is called we want to run this method(* means it is checking for all the method)
    public  void LogMethodExecuted(JoinPoint jp){
        log.info("Method Executed:"+jp.getSignature().getName());
    }
    @AfterThrowing("execution(* org.spring.rest.demo.service.JobService.getAllJob(..)) || execution(* org.spring.rest.demo.service.JobService.updateJob(..))")// whenever the method is called we want to run this method(* means it is checking for all the method)
    public  void LogMethodException(JoinPoint jp){
        log.info("Method found exception:"+jp.getSignature().getName());
    }
    @AfterReturning("execution(* org.spring.rest.demo.service.JobService.getAllJob(..)) || execution(* org.spring.rest.demo.service.JobService.updateJob(..))")// whenever the method is called we want to run this method(* means it is checking for all the method)
    public  void LogMethodSuccess(JoinPoint jp){
        log.info("Method Executed successfully"+jp.getSignature().getName());
    }
}
