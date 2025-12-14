package com.automation.exercise.common.keyword;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class WebUI {
    private static final Logger LOGGER = LoggerFactory.getLogger(WebUI.class);
    private WebDriver driver;

    public void openBrowser(String browser, String... url) {
        try {
            LOGGER.info("Opening browser: {}", browser.toUpperCase());
            switch (browser.toUpperCase()) {
                case "CHROME":
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                    break;
                case "FIREFOX":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    break;
                case "EDGE":
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                    break;
            }
        } catch (Exception e) {
            LOGGER.error("Failed to open browser: {}", browser, e.getMessage());
        }
        String rawUrl = url.length > 0 ? url[0] : "";
        if (!rawUrl.isEmpty()) {
            try {
                LOGGER.info("Navigating to URL: {}", url);
                driver.get(rawUrl);
                LOGGER.info("Navigated to URL: {}", url);
            } catch (Exception e) {
                LOGGER.error("Failed to navigate to URL: {}", url, e.getMessage());
            }
        }
    }

    public void closeBrowser() {
        try {
            LOGGER.info("Closing browser");
            driver.close();
            LOGGER.info("Closed browser");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String getTitle() {
        try {
            LOGGER.info("Getting title of page");
            String title = driver.getTitle();
            LOGGER.info("Title of page is: '{}'", title);
        } catch (Exception e) {
            LOGGER.error("Failed to get title: {}", e.getMessage());
        }
        return "";
    }

    public boolean verifyTitle(String expectedTitle) {
        try {
            LOGGER.info("Verifying title of page");
            String actualTitle = driver.getTitle();
            if (expectedTitle.equals(driver.getTitle())) {
                LOGGER.info("Expected title '{}' and Actual title '{}' are the same", expectedTitle, actualTitle);
                return true;
            }
            LOGGER.info("Expected title '{}' and Actual title '{}' are not the same", expectedTitle, actualTitle);
        } catch (Exception e) {
            LOGGER.error("Failed to verify title: {}", e.getMessage());
        }
        return false;
    }

    public void navigateToUrl(String url) {
        try {
            LOGGER.info("Navigating to URL: {}", url);
            driver.navigate().to(url);
            LOGGER.info("Navigated to URL: {}", url);
        } catch (Exception e) {
            LOGGER.error("Failed to navigate to URL: {}. Root cause: {}", url, e.getMessage());
        }
    }

    public void refresh() {
        try {
            LOGGER.info("Refreshing browser");
            driver.navigate().refresh();
            LOGGER.info("Refreshed browser");
        } catch (Exception e) {
            LOGGER.error("Failed to refresh page. Root cause: {}", e.getMessage());
        }
    }

    public void forward() {
        try {
            LOGGER.info("Forwarding browser");
            driver.navigate().forward();
            LOGGER.info("Forwarded browser");
        } catch (Exception e) {
            LOGGER.error("Failed to forward page,  Root cause: {}", e.getMessage());
        }
    }

    public void back() {
        try {
            LOGGER.info("Backing browser");
            driver.navigate().back();
            LOGGER.info("Backed browser");
        } catch (Exception e) {
            LOGGER.error("Failed to back page,  Root cause: {}", e.getMessage());
        }
    }

    public void maximizeWindow() {
        try {
            LOGGER.info("Maximizing window");
            driver.manage().window().maximize();
            LOGGER.info("Maximized window");
        } catch (Exception e) {
            LOGGER.error("Failed to maximize window,  Root cause: {}", e.getMessage());
        }
    }

    public void delayInSeconds(int seconds) {
        try {
            LOGGER.info("Delaying in {} seconds", seconds);
            Thread.sleep(seconds * 1000);
            LOGGER.info("Delayed in {} seconds", seconds);
        } catch (Exception e) {
            LOGGER.error("Failed to delay in seconds: {}", e.getMessage());
        }
    }
}
