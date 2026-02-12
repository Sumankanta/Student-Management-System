package com.sms.main;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggingDemo {
    private static final Logger logger = LogManager.getLogger(LoggingDemo.class);

    public static void main(String[] args) {
        logger.info("INFO: Logging system check started");
        logger.warn("WARN: This is just a test warning");
        logger.error("ERROR: Simulated error for testing");
    }
}
