package com.bai1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceTrackingAspect {

    @Around("""
        execution(* com.bai1.service.ProductService.inspectInventory(..))
        """)
    public Object trackPerformance(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info("inspectInventory took {} ms", (end - start));
        System.out.println("inspectInventory took " + (end - start) + " ms");

        return result;
    }
}