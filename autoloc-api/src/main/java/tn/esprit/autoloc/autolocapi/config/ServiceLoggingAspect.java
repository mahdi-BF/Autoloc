package tn.esprit.autoloc.autolocapi.config;

import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Trace les appels et les résultats des méthodes publiques de la couche service. */
@Aspect
@Component
public class ServiceLoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(ServiceLoggingAspect.class);

    @Before("execution(public * tn.esprit.autoloc.autolocapi.service..*(..))")
    public void logBefore(org.aspectj.lang.JoinPoint joinPoint) {
        log.info("[BEFORE] {}.{} paramètres={}",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName(), Arrays.deepToString(joinPoint.getArgs()));
    }

    @Around("execution(public * tn.esprit.autoloc.autolocapi.service..*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();
        try {
            Object result = joinPoint.proceed();
            log.info("[AROUND] {} terminé en {} ms",
                    joinPoint.getSignature().toShortString(),
                    (System.nanoTime() - start) / 1_000_000);
            return result;
        } catch (Throwable exception) {
            log.error("[AROUND] {} interrompu : {}",
                    joinPoint.getSignature().toShortString(), exception.getMessage());
            throw exception;
        }
    }

    @AfterReturning(pointcut = "execution(public * tn.esprit.autoloc.autolocapi.service..*(..))", returning = "result")
    public void logAfterReturning(org.aspectj.lang.JoinPoint joinPoint, Object result) {
        log.info("[AFTER_RETURNING] {} résultat={}",
                joinPoint.getSignature().toShortString(), result);
    }

    @AfterThrowing(pointcut = "execution(public * tn.esprit.autoloc.autolocapi.service..*(..))", throwing = "exception")
    public void logAfterThrowing(org.aspectj.lang.JoinPoint joinPoint, Throwable exception) {
        log.warn("[AFTER_THROWING] {} exception={} : {}",
                joinPoint.getSignature().toShortString(),
                exception.getClass().getSimpleName(), exception.getMessage());
    }

    @After("execution(public * tn.esprit.autoloc.autolocapi.service..*(..))")
    public void logAfter(org.aspectj.lang.JoinPoint joinPoint) {
        log.info("[AFTER] Fin de l'appel à {}", joinPoint.getSignature().toShortString());
    }
}
