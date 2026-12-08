package com.learnpath.stqa.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures browser screenshots to the screenshots/ directory for reporting and debugging.
 */
public final class ScreenshotUtil {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtil() {}

    public static String capture(WebDriver driver, String name) {
        if (driver == null) {
            return null;
        }
        try {
            Path dir = Paths.get("screenshots");
            Files.createDirectories(dir);
            String safeName = name.replaceAll("[^a-zA-Z0-9_-]", "_");
            String fileName = safeName + "_" + LocalDateTime.now().format(FORMATTER) + ".png";
            Path target = dir.resolve(fileName);
            Path source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
            return target.toAbsolutePath().toString();
        } catch (IOException e) {
            LoggerUtil.getLogger(ScreenshotUtil.class).warn("Failed to capture screenshot {}", name, e);
            return null;
        }
    }
}
