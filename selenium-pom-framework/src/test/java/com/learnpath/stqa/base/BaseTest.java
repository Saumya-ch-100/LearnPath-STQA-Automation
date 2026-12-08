package com.learnpath.stqa.base;

import com.learnpath.stqa.utils.ConfigReader;
import com.learnpath.stqa.utils.LoggerUtil;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

/**
 * Base test class managing WebDriver setup/teardown and test data provisioning.
 */
public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    protected final Logger log = LoggerUtil.getLogger(getClass());
    protected String baseUrl;
    protected String apiUrl;

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        baseUrl = ConfigReader.get("baseUrl");
        apiUrl = ConfigReader.get("apiUrl");

        ChromeOptions options = new ChromeOptions();
        if (ConfigReader.getBoolean("headless", true)) {
            options.addArguments("--headless=new");
        }
        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--window-size=1440,900",
                "--disable-gpu"
        );

        WebDriver webDriver = new ChromeDriver(options);
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        DRIVER.set(webDriver);
        log.info("Initialized ChromeDriver (headless={}) targeting {}",
                ConfigReader.getBoolean("headless", true), baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver webDriver = DRIVER.get();
        if (webDriver != null) {
            webDriver.quit();
            DRIVER.remove();
            log.info("Closed ChromeDriver session");
        }
    }

    /**
     * Registers a fresh learner via backend API and marks onboarding skipped so tests start cleanly on /dashboard.
     */
    protected String[] provisionLearnerUser(String prefix) {
        String unique = prefix + "_" + System.currentTimeMillis();
        String email = unique + "@test.com";
        String password = "Password@123";
        String name = "Learner " + prefix;

        try {
            String registerPayload = String.format(
                    "{\"name\":\"%s\",\"email\":\"%s\",\"password\":\"%s\",\"role\":\"learner\"}",
                    name, email, password
            );
            String response = postJson(apiUrl + "/auth/register", registerPayload, null);
            String token = extractJsonField(response, "token");
            if (token != null) {
                postJson(apiUrl + "/onboarding/skip", "{}", token);
            }
            log.info("Provisioned isolated learner user: {}", email);
            return new String[]{name, email, password};
        } catch (Exception e) {
            throw new RuntimeException("Failed to provision learner user via API", e);
        }
    }

    protected void ensureUserOnboardingSkipped(String email, String password) {
        try {
            String loginPayload = String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password);
            String response = postJson(apiUrl + "/auth/login", loginPayload, null);
            String token = extractJsonField(response, "token");
            if (token != null) {
                postJson(apiUrl + "/onboarding/skip", "{}", token);
            }
        } catch (Exception e) {
            log.warn("Could not skip onboarding for {}: {}", email, e.getMessage());
        }
    }

    private String postJson(String endpoint, String jsonBody, String bearerToken) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(endpoint).openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        if (bearerToken != null) {
            conn.setRequestProperty("Authorization", "Bearer " + bearerToken);
        }
        conn.setDoOutput(true);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonBody.getBytes(StandardCharsets.UTF_8));
        }
        int status = conn.getResponseCode();
        if (status >= 400) {
            throw new RuntimeException("HTTP " + status + " calling " + endpoint);
        }
        return new String(conn.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
    }

    private String extractJsonField(String json, String field) {
        String key = "\"" + field + "\":\"";
        int start = json.indexOf(key);
        if (start < 0) return null;
        start += key.length();
        int end = json.indexOf("\"", start);
        return end > start ? json.substring(start, end) : null;
    }
}
