package org.spring.rest.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceAspect {

    private final static Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("* org.spring.rest.demo.service.JobService.*(..))")
    public Object performanceTime(ProceedingJoinPoint jp) throws Throwable {
        long start = System.currentTimeMillis();
        Object onj = jp.proceed();
         long end = System.currentTimeMillis();
         log.info("Time take to performance is "+(end-start)+"ms");
         return onj;
    }
}
