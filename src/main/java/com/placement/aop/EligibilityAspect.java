package com.placement.aop;

import com.placement.exception.NotEligibleException;
import com.placement.service.NotificationService;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class EligibilityAspect {
    private static final Logger log = LoggerFactory.getLogger(EligibilityAspect.class);
    private final NotificationService notifications;

    public EligibilityAspect(NotificationService notifications) {
        this.notifications = notifications;
    }

    // Runs only when evaluate() throws NotEligibleException
    @AfterThrowing(pointcut = "execution(* com.placement.service.EligibilityService.evaluate(..))", throwing = "ex")
    public void sendNotification(NotEligibleException ex) {
        try {
            notifications.notifyStudent(ex.getStudent(), ex.getReasons());
        } catch (RuntimeException failure) {
            // A failed notification must not hide the eligibility result
            log.error("Notification failed", failure);
        }
    }
}
