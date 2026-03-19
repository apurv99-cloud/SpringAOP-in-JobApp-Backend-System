
package com.example.demo.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    // return type, class-name.method name(args)
    // @Before("execution(* com.example.demo..*(..))")
    // public void logMethodCall() {
    // LOGGER.info("method called");
    // }
    @Before("execution(* com.example.demo.service.JobService.getAllJobs(..)) || execution(* com.example.demo.service.JobService.updateJob(..)) ")
    public void logMethodCall(JoinPoint jp) {
        LOGGER.info("method called is " + jp.getSignature().getName());
    }
    @After("execution(* com.example.demo.service.JobService.getAllJobs(..)) || execution(* com.example.demo.service.JobService.updateJob(..)) ")
    public void logMethodExecute(JoinPoint jp) {
        LOGGER.info("method is executed " + jp.getSignature().getName());
    }

    // This is will only be applied when there will be some issues
    @AfterThrowing("execution(* com.example.demo.service.JobService.getAllJobs(..)) || execution(* com.example.demo.service.JobService.updateJob(..)) ")
    public void logMethodCrash(JoinPoint jp) {
        LOGGER.info("method has some issue " + jp.getSignature().getName());
    }
    @AfterReturning("execution(* com.example.demo.service.JobService.getAllJobs(..)) || execution(* com.example.demo.service.JobService.updateJob(..)) ")
    public void logMethodCrashImproved(JoinPoint jp) {
        LOGGER.info("method executed successfully " + jp.getSignature().getName());
    }

}
