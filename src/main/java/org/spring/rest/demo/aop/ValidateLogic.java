package org.spring.rest.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidateLogic {
    private final static Logger log = LoggerFactory.getLogger(ValidateLogic.class);


    @Around("execution(* org.spring.rest.demo.service.JobService.getJob(..)) && args(postId)")// fetchs the post IfD from the argumen
    public Object validate(ProceedingJoinPoint pjp,int postId) throws Throwable
    {
        if(postId < 0){
            log.info("Post id is negative");
            postId = -postId;
            log.info("Updated the post id value");
        }
        Object obj = pjp.proceed(new  Object[]{postId}); // to pass the new params
        return obj;
    }
}
