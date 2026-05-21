package org.example.ex_02.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Giả lập user hiện tại
    private String currentUserRole = "USER";

    @Before("execution(* org.example.ex_02.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {

        if (!"ADMIN".equals(currentUserRole)) {

            throw new RuntimeException(
                    "TRUY CẬP BỊ TỪ CHỐI! User không có quyền thực hiện: "
                            + joinPoint.getSignature().getName()
            );
        }
    }
}