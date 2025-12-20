package com.automation.exercise.common.keyword;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import java.util.List;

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

    public WebElement findWebElement(String locator) {
        try {
            LOGGER.info("Finding web element: {}", locator);
            WebElement element = driver.findElement(By.xpath(locator));
            LOGGER.info("Found web element: {}", locator);
            return element;
        } catch (Exception e) {
            LOGGER.error("Failed to find web element: {}. Root cause: {}", locator, e.getMessage());
        }
        return null;
    }

    private By findBy(String locator) {
        String prefix = StringUtils.substringBefore(locator, ":");
        String locatorValue = StringUtils.substringAfter(locator, ":");
        return switch (prefix) {
            case "id" -> By.id(locatorValue);
            case "name" -> By.name(locatorValue);
            case "xpath" -> By.xpath(locatorValue);
            case "css" -> By.cssSelector(locatorValue);
            case "link" -> By.linkText(locatorValue);
            case "tag" -> By.tagName(locatorValue);
            case "class" -> By.className(locatorValue);
            default -> By.xpath(locator);
        };

    }

    public void clearWebElement(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Removing web element: {}", locator);
            element.clear();
            LOGGER.info("Removed web element: {}", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to clear web element: {}. Root cause: {}", locator, e.getMessage());
        }
    }

    public void type(String locator, String text) {
        WebElement element = driver.findElement(findBy(locator));
        try {
            LOGGER.info("Sending keys to element: {}", locator);
            element.sendKeys(text);
            LOGGER.info("Sending keys to element: {}", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to send keys to element: {}. Root cause: {}", locator, e.getMessage());
        }
    }

    public void click(String locator) {
        WebElement element = driver.findElement(findBy(locator));
        try {
            LOGGER.info("Clicking on element: {}", locator);
            element.click();
            LOGGER.info("Clicked on element: {}", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to click on element: {}. Root cause: {}", locator, e.getMessage());
        }
    }

    public void submit(String locator) {
        WebElement element = driver.findElement(findBy(locator));
        try {
            LOGGER.info("Submitting element: {}", locator);
            element.submit();
            LOGGER.info("Submitted element: {}", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to submit element: {}. Root cause: {}", locator, e.getMessage());
        }
    }

    public String getText(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Getting text from element: {}", locator);
            String text = element.getText();
            LOGGER.info("Getting text from element: {}. Root cause: {}", locator, text);
            return text;
        } catch (Exception e) {
            LOGGER.error("Failed to get text from element: {}. Root cause: {}", locator, e.getMessage());
        }
        return "";
    }

    public boolean verifyElementIsVisible(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Verifying element is visible: '{}'", locator);
            boolean isDisplayed = element.isDisplayed();
            if (isDisplayed) {
                LOGGER.info("Element is visible: '{}'", locator);
                return true;
            }
            LOGGER.info("Element is not visible: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element is visible: {}. Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean verifyElementIsNotVisible(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Verifying element is not visible: '{}'", locator);
            boolean isDisplayed = element.isDisplayed();
            if (!isDisplayed) {
                LOGGER.info("Element is not visible: '{}'", locator);
                return true;
            }
            LOGGER.info("Element is visible: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element is not visible: {}. Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean verifyElementPresent(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Verifying element present '{}'", locator);
            if (element != null) {
                LOGGER.info("Element present '{}'", locator);
                return true;
            }
            LOGGER.info("Element is not present: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element present '{}', Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean verifyElementText(String locator, String expectedText) {
        WebElement element = findWebElement(locator);
        try {
            String actualText = element.getText();
            if (actualText.equals(expectedText)) {
                LOGGER.info("Element text '{}' matches expected text '{}'", locator, expectedText);
                return true;
            }
            LOGGER.info("Element text '{}' does not match expected text '{}'", locator, expectedText);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element text '{}', Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public List<WebElement> findWebElements(String locator) {
        try {
            LOGGER.info("Finding web elements: '{}'", locator);
            List<WebElement> elements = driver.findElements(findBy(locator));
            LOGGER.info("Found web elements: '{}'", locator);
            return elements;
        } catch (Exception e) {
            LOGGER.info("Failed to find web elements: '{}', Root cause: {}", locator, e.getMessage());
        }
        return null;
    }
}
