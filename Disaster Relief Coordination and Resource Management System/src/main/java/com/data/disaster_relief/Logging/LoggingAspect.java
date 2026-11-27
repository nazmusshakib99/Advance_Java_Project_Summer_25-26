

package com.data.disaster_relief.Logging;

import com.data.disaster_relief.Repository.SystemActivityRepository;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            Logger.getLogger("LoggingAspect");

    private final SystemActivityRepository systemActivityRepository;

    public LoggingAspect(SystemActivityRepository systemActivityRepository) {
        this.systemActivityRepository = systemActivityRepository;
    }

    @Before(
            "execution(* com.data.disaster_relief.Service.*.*(..))"
    )
    public void log(JoinPoint joinPoint) {

        String username;

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null) {
            username = "anonymous";
        } else {
            username = authentication.getName();
        }

        String methodName =
                joinPoint.getSignature().getName();

        logger.info(
                username +
                        " is accessing service method: " +
                        methodName
        );

        // Persist the activity so Administrators can review it via "View System Activities".
        try {
            systemActivityRepository.save(username, "Accessed service method: " + methodName);
        } catch (Exception e) {
            logger.warning("Failed to persist system activity: " + e.getMessage());
        }
    }
}


