package aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Date;

@Aspect
@Component
public class LoggingAspect {

    // execution(modifiers-pattern? ret-type-pattern declaring-type-pattern? name-pattern(param-pattern) throws-pattern?)

    @Before("execution(public * service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("AOP: Entering method -> "
                + joinPoint.getSignature().getName());
    }

    @Around("execution(public * service.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        // 1. Before logic
        System.out.println("AOP Around: Starting " + joinPoint.getSignature().getName());

        // 2. Execute the actual method
        Object result = joinPoint.proceed();

        // 3. After logic
        long executionTime = System.currentTimeMillis() - start;
        System.out.println("AOP Around: " + joinPoint.getSignature().getName() + " finished.");
        System.out.println("Result: " + result);
        System.out.println("Execution time: " + executionTime + "ms");

        return result;
    }

}
