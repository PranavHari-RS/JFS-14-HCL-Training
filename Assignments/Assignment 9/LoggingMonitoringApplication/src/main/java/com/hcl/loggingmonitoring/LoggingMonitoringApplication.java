package com.hcl.loggingmonitoring;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class LoggingMonitoringApplication {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingMonitoringApplication.class);

    public static void main(String[] args) {

        SpringApplication.run(
                LoggingMonitoringApplication.class, args
        );
    }

    @EventListener(ApplicationReadyEvent.class)
    public void applicationReady() {

        logger.info("Logging Monitoring Application started successfully");
        logger.info("Application is ready to accept requests");
    }
}