package com.example.aopDemo.aspect;

import com.example.aopDemo.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(String com.example.aopDemo.service.StudentService.createStudent())")
//    public void logBeforeMethod(JoinPoint joinPoint){
//        System.out.println("Student is going to be saved");
//
//        Object[] arr = joinPoint.getArgs();
//
////        boolean allowed = false;
////        if(!allowed){
////            throw new RuntimeException("Method not allowed");
////        }
//    }

//    @AfterReturning(
//       value = "execution(" +
//               "* com.example.aopDemo.service.StudentService" +
//               ".createStudent(..))",
//       returning = "result")
//    public void logAfterReturningMethod(Student result){
////        System.out.println("logAfterReturningMethod called");
////        String s = "Target method returned : " +  result;
////        System.out.println(s);
//
//        result.setName("Rudraksh");
//        result.setAge(20);
//
//        System.out.println("Intercepted createStudent()");
//    }

//    @AfterThrowing(
//        value = "execution(* com.example.aopDemo.service.StudentService.createStudent(..))",
//        throwing = "exception")
//    public void logAfterThrowingMethod(Throwable exception){
//        System.out.println("Exception type : " + exception.getClass().getName());
//        System.out.println("Exception message : " + exception.getMessage());
//    }

//    @After(
//            value = "execution(* com.example.aopDemo.service.StudentService.createStudent(..))")
//    public void logAfterMethod(){
//        System.out.println("logAfterMethod executed");
//    }

//    @Around(
//            value = "execution(* com.example.aopDemo.service.StudentService.createStudent(..))")
//    public Object logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        System.out.println("Starting :" + joinPoint.getSignature().getName());
//        try {
//            Object result =joinPoint.proceed();
//            System.out.println("Execution successful");
//            return result;
//        }catch (Exception e){
//            System.out.println("Execution failed :" + e.getMessage());
//            throw e;
//        }
//        finally {
//            System.out.println("Execution completed");
//        }
//
//    }

    @Around(
            value = "execution(* com.example.aopDemo.service.StudentService.dummyMethod(..))")
    public Object logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        Object[] arr = joinPoint.getArgs();
//        String originalString =(String)arr[0];
//        String modifiedString = originalString.toUpperCase();
//
//        Object[] modifiedArr = {
//                modifiedString
//        };
//
//        String returnType = (String)joinPoint.proceed(modifiedArr);
//        returnType = returnType + " : String Intercepted";
//        return returnType;

        Object return1 = joinPoint.proceed();

        System.out.println("Intercepted request calling again");

        Object return2 = joinPoint.proceed();

        return return2;

    }

}
