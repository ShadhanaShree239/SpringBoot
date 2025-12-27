package com.examly.springapp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

@Aspect
@Component
public class LoggingAspect {

    private static final String LOG_DIR = "logs";
    private static final String LOG_FILE = LOG_DIR + "/app.log";

    public LoggingAspect() throws IOException {
        File dir = new File(LOG_DIR);
        if (!dir.exists()) dir.mkdirs();

        File file = new File(LOG_FILE);
        if (!file.exists()) file.createNewFile();
    }

    @Before("execution(* com.examly.springapp.controller.*.*(..))")
    public void logBefore(JoinPoint joinPoint) throws IOException {
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write(LocalDateTime.now() + " - Before: " + joinPoint.getSignature() + "\n");
        }
    }

    @After("execution(* com.examly.springapp.controller.*.*(..))")
    public void logAfter(JoinPoint joinPoint) throws IOException {
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write(LocalDateTime.now() + " - After: " + joinPoint.getSignature() + "\n");
        }
    }
}

