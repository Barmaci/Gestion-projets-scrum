package com.ensa.scrum.audit;

import com.ensa.scrum.auth.AuthUserDetails;
import com.ensa.scrum.auth.dto.LoginRequest;
import com.ensa.scrum.dto.task.ResponseTaskDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Aspect
@Component
@Slf4j(topic = "AUDIT_LOG")
public class AuditAspect {

    @Around("@annotation(audited)")
    public Object logAuditedOperation(ProceedingJoinPoint joinPoint, Audited audited) throws Throwable {
        long startedAt = System.nanoTime();

        try {
            Object result = joinPoint.proceed();
            log.info("timestamp={} action={} outcome=SUCCESS actor_id={} actor_email={} resource_id={} status={} task_count={} method={} duration_ms={}",
                    Instant.now(), audited.action(), actorId(), actorEmail(joinPoint),
                    resourceId(joinPoint, audited), status(joinPoint, result, audited),
                    taskCount(result), joinPoint.getSignature().toShortString(),
                    (System.nanoTime() - startedAt) / 1_000_000);
            return result;
        } catch (Throwable exception) {
            log.warn("timestamp={} action={} outcome=FAILURE actor_id={} actor_email={} resource_id={} status={} method={} duration_ms={} error={}",
                    Instant.now(), audited.action(), actorId(), actorEmail(joinPoint),
                    resourceId(joinPoint, audited), status(joinPoint, null, audited),
                    joinPoint.getSignature().toShortString(),
                    (System.nanoTime() - startedAt) / 1_000_000,
                    exception.getClass().getSimpleName());
            throw exception;
        }
    }

    private String actorId() {
        return Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication())
                .map(Authentication::getPrincipal)
                .filter(AuthUserDetails.class::isInstance)
                .map(AuthUserDetails.class::cast)
                .map(user -> user.getId().toString())
                .orElse("ANONYMOUS");
    }

    private String actorEmail(ProceedingJoinPoint joinPoint) {
        return Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication())
                .map(Authentication::getPrincipal)
                .filter(AuthUserDetails.class::isInstance)
                .map(AuthUserDetails.class::cast)
                .map(AuthUserDetails::getUsername)
                .or(() -> Arrays.stream(joinPoint.getArgs())
                        .filter(LoginRequest.class::isInstance)
                        .map(LoginRequest.class::cast)
                        .map(LoginRequest::email)
                        .findFirst())
                .orElse("ANONYMOUS");
    }

    private Object resourceId(ProceedingJoinPoint joinPoint, Audited audited) {
        return Optional.of(audited.resourceIdArgIndex())
                .filter(index -> index >= 0)
                .map(index -> joinPoint.getArgs()[index])
                .orElse("-");
    }

    private Object status(ProceedingJoinPoint joinPoint, Object result, Audited audited) {
        return Optional.ofNullable(result)
                .filter(ResponseTaskDto.class::isInstance)
                .map(ResponseTaskDto.class::cast)
                .map(ResponseTaskDto::status)
                .map(Object.class::cast)
                .or(() -> Optional.ofNullable(result)
                        .filter(ResponseUserStoryDto.class::isInstance)
                        .map(ResponseUserStoryDto.class::cast)
                        .map(ResponseUserStoryDto::status)
                        .map(Object.class::cast))
                .or(() -> Optional.of(audited.statusArgIndex())
                        .filter(index -> index >= 0)
                        .map(index -> joinPoint.getArgs()[index]))
                .orElse("-");
    }

    private int taskCount(Object result) {
        return Optional.ofNullable(result)
                .filter(List.class::isInstance)
                .map(List.class::cast)
                .map(List::size)
                .orElse(0);
    }
}
