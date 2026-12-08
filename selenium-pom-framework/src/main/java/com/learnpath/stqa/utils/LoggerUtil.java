package com.learnpath.stqa.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Central Log4j2 logger provider for page objects and test classes.
 */
public final class LoggerUtil {
    private LoggerUtil() {}

    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }
}
