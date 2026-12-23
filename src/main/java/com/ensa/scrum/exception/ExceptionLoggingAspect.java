package com.ensa.scrum.exception;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Aspect
@Component
@Slf4j
public class ExceptionLoggingAspect {

    @AfterThrowing(
            pointcut = "execution(* com.ensa.scrum.service..*(..)) || "
                    + "execution(* com.ensa.scrum.auth.service..*(..)) ",
            throwing = "exception"
    )
    public void logThrownException(JoinPoint joinPoint, Throwable exception) {
        if (exception instanceof ResponseStatusException) {
            return;
        }

        String method = joinPoint.getSignature().toShortString();
        log.error("Unexpected exception in {}", method, exception);
    }
}
