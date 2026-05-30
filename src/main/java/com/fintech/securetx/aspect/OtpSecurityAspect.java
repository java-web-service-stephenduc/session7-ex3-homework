package com.fintech.securetx.aspect;

import com.fintech.securetx.annotation.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    private static final String VALID_OTP = "123456";

    @Around("@annotation(requiresOTP)")
    public Object validateOtp(ProceedingJoinPoint joinPoint, RequiresOTP requiresOTP) throws Throwable {
        String otp = extractLastStringArgument(joinPoint.getArgs());
        if (otp == null || otp.isBlank()) {
            throw new IllegalArgumentException("OTP is required: value cannot be null or blank");
        }

        if (!VALID_OTP.equals(otp)) {
            throw new RuntimeException("OTP verification failed");
        }

        return joinPoint.proceed();
    }

    private String extractLastStringArgument(Object[] args) {
        if (args == null || args.length == 0) {
            return null;
        }

        for (int i = args.length - 1; i >= 0; i--) {
            if (args[i] instanceof String value) {
                return value;
            }
        }

        return null;
    }
}

