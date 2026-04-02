package com.automation.exercise.common.keyword;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Attachment;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class WebUI {
    private static final Logger LOGGER = LoggerFactory.getLogger(WebUI.class);
    private WebDriver driver;
    private final int DEFAULT_TIMEOUT = 30;
    private static String REMOTE_URL =   "http://localhost:4444";            //"http://192.168.2.6:4444/wd/hub"

    public void openBrowser(String browser, String... url) {
        try {
            LOGGER.info("Opening browser: {}", browser.toUpperCase());
            switch (browser.trim().toUpperCase()) {
                case "CHROME":
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                    break;
                case "CHROME_HEADLESS":
                    ChromeOptions options1 = new ChromeOptions();
                    options1.addArguments("--headless=new");
                    driver = new ChromeDriver(options1);
                    break;
                case "FIREFOX":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    break;
                case "FIREFOX_HEADLESS":
                    FirefoxOptions options2 = new FirefoxOptions();
                    options2.addArguments("--headless");
                    driver = new FirefoxDriver(options2);
                    break;
                case "EDGE":
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                    break;
                case "CHROME_REMOTE":
                    ChromeOptions remoteOptions = new ChromeOptions();
                    remoteOptions.addArguments("--remote-allow-origins=*");
                    remoteOptions.setCapability("browserName", "chrome");
                    remoteOptions.addArguments("--headless=new");
                    remoteOptions.addArguments("--window-size=1920,1080");
                    driver = new RemoteWebDriver(new URL(REMOTE_URL), remoteOptions);
                    break;
                case "FIREFOX_REMOTE":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    firefoxOptions.setCapability("browserName", "firefox");
                    firefoxOptions.addArguments("--headless");
                    firefoxOptions.addArguments("--window-size=1920,1080");
                    driver = new RemoteWebDriver(new URL(REMOTE_URL), firefoxOptions);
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
                LOGGER.info("Browser param raw = [{}]", browser);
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
        long startTime = 0;
        long endTime = 0;
        double totalTime = 0;
        try {
            LOGGER.info("Finding web element: {}", locator);
            //explicit wait
            Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(findBy(locator)));
            startTime = System.currentTimeMillis();
            endTime = System.currentTimeMillis();
            totalTime = (double) (endTime - startTime) / 1000;
            // WebElement element = driver.findElement(By.xpath(locator));
            LOGGER.info("Found web element: {}", locator);
            LOGGER.info("Time taken to find web element: {}", totalTime);
            return element;
        } catch (Exception e) {
            endTime = System.currentTimeMillis();
            totalTime = (double) (endTime - startTime) / 1000;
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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(findBy(locator))
        );
        wait.until(ExpectedConditions.elementToBeClickable(element));
        try {
            LOGGER.info("Sending keys to element: {}", locator);
            element.clear();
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
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            element = wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            LOGGER.info("Clicked on element: {}", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to click on element: {}. Root cause: {}", locator, e.getMessage());
        }
    }

    public void click(WebElement webElement) {
        try {
            LOGGER.info("Clicking on element: {}", webElement);
            webElement.click();
            LOGGER.info("Clicked on element: {}", webElement);
        } catch (Exception e) {
            LOGGER.error("Failed to click on element: {}. Root cause: {}", webElement, e.getMessage());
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

    public String getText(WebElement webElement) {
        try {
            LOGGER.info("Getting text from element: {}", webElement);
            String text = webElement.getText();
            LOGGER.info("Getting text from element: {}. Root cause: {}", webElement, text);
            return text;
        } catch (Exception e) {
            LOGGER.error("Failed to get text from element: {}. Root cause: {}", webElement, e.getMessage());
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
            LOGGER.error("Failed to find web elements: '{}', Root cause: {}", locator, e.getMessage());
        }
        return null;
    }

    public boolean verifyElementEnabled(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Verifying element enabled: '{}'", locator);
            boolean isEnabled = element.isEnabled();
            if (isEnabled) {
                LOGGER.info("Element enabled: '{}'", locator);
                return true;
            }
            LOGGER.error("Element is not enabled: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element enabled: '{}', Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean verifyElementDisabled(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Verifying element disabled: '{}'", locator);
            boolean isEnabled = element.isEnabled();
            if (!isEnabled) {
                LOGGER.info("Element disabled: '{}'", locator);
                return true;
            }
            LOGGER.error("Element is enabled: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element disabled: {}, Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean verifyElementSelected(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Verifying element selected: '{}'", locator);
            boolean isSelected = element.isSelected();
            if (isSelected) {
                LOGGER.info("Element selected '{}'", locator);
                return true;
            }
            LOGGER.error("Element is not selected: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element selected: {}, Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean verifyElementUnselected(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Verifying element unselected: '{}'", locator);
            boolean isSelected = element.isSelected();
            if (!isSelected) {
                LOGGER.info("Element unselected: '{}'", locator);
                return true;
            }
            LOGGER.error("Element is not selected: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element unselected: {}, Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean waitForElementVisible(String locator, int... timeouts) {
        int waitTime = timeouts.length > 0 ? timeouts[0] : DEFAULT_TIMEOUT;
        try {
            LOGGER.info("Waiting for element visibility: '{}'", locator);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
            WebElement we = wait.until(ExpectedConditions.visibilityOfElementLocated(findBy(locator)));
            if (we != null) {
                LOGGER.info("Element visibility: '{}'", locator);
                return true;
            }
            LOGGER.error("Element is not visible: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("waitForElementVisible: '{}', Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean waitForElementInvisible(String locator, int... timeouts) {
        int waitTime = timeouts.length > 0 ? timeouts[0] : DEFAULT_TIMEOUT;
        try {
            LOGGER.info("Waiting for element invisible: '{}'", locator);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
            boolean isinVisible = wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy(locator)));
            if (isinVisible) {
                LOGGER.info("Element invisible: '{}'", locator);
                return true;
            }
            LOGGER.error("Element is not visible: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("waitForElementInvisible: '{}', Root cause: {}", locator, e.getMessage());
        }
        return false;
    }

    public void selectOptionByIndex(int index, String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Selecting option by index: '{}'", locator);
            Select select = new Select(element);
            select.selectByIndex(index);
            LOGGER.info("Selected option by index: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("selectOptionByIndex: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void selectOptionByValue(String value, String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Selecting option by value: '{}'", locator);
            Select select = new Select(element);
            select.selectByValue(value);
            LOGGER.info("Selected option by value: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("selectOptionByValue: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void selectOptionByLabel(String text, String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Selecting option by text: '{}'", locator);
            Select select = new Select(element);
            select.selectByVisibleText(text);
            LOGGER.info("Selected option by text: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("selectOptionByText: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void switchToWindowByIndex(int index) {
        try {
            LOGGER.info("Switching to window by index: '{}'", index);
            Set<String> windowHandles = driver.getWindowHandles();
            Iterator<String> iterator = windowHandles.iterator();
            int count = 0;
            while (iterator.hasNext()) {
                String windowHandle = iterator.next();
                if (count == index) {
                    driver.switchTo().window(windowHandle);
                    LOGGER.info("Switching to window by index: '{}'", windowHandle);
                    return;
                }
                count++;
            }

        } catch (Exception e) {
            LOGGER.error("switchToWindowByIndex: '{}', Root cause: {}", index, e.getMessage());
        }
    }

    public void closeWindowByIndex(int index) {
        try {
            LOGGER.info("Closing window by index: '{}'", index);
            Set<String> windowHandles = driver.getWindowHandles();
            Iterator<String> iterator = windowHandles.iterator();
            while (iterator.hasNext()) {
                String windowHandle = iterator.next();
                if (index == index) {
                    driver.close();
                    LOGGER.info("Closing window by index: '{}'", windowHandle);
                }
            }
        } catch (Exception e) {
            LOGGER.error("closeWindowByIndex: '{}', Root cause: {}", index, e.getMessage());
        }
    }

    public void closeWindowByUrl(String url) {
        try {
            LOGGER.info("Closing window by url: '{}'", url);
            Set<String> windowHandles = driver.getWindowHandles();
            Iterator<String> iterator = windowHandles.iterator();
            while (iterator.hasNext()) {
                String windowHandle = iterator.next();
                driver.switchTo().window(windowHandle);
                if (driver.getCurrentUrl().equals(url)) {
                    driver.close();
                    LOGGER.info("Closing window by url: '{}'", url);
                }
            }
        } catch (Exception e) {
            LOGGER.error("closeWindowByUrl: '{}', Root cause: {}", url, e.getMessage());
        }
    }

    public void switchToWindowByTitle(String title) {
        try {
            LOGGER.info("Switching to window by title: '{}'", title);
            Set<String> windowHandles = driver.getWindowHandles();
            Iterator<String> iterator = windowHandles.iterator();
            while (iterator.hasNext()) {
                String windowHandle = iterator.next();
                if (windowHandles.contains(title)) {
                    driver.switchTo().window(windowHandle);
                }
            }
        } catch (Exception e) {
            LOGGER.error("switchToWindowByTitle: '{}', Root cause: {}", title, e.getMessage());
        }
    }

    public void switchToWindowByUrl(String url) {
        try {
            LOGGER.info("Switching to window by url: '{}'", url);
            Set<String> windowHandles = driver.getWindowHandles();
            Iterator<String> iterator = windowHandles.iterator();
            while (iterator.hasNext()) {
                String windowHandle = iterator.next();
                if (windowHandles.contains(url)) {
                    driver.switchTo().window(windowHandle);
                }
            }

        } catch (Exception e) {
            LOGGER.error("switchToWindowByUrl: '{}', Root cause: {}", url, e.getMessage());
        }
    }

    public void acceptAlert() {
        try {
            LOGGER.info("Accepting alert");
            driver.switchTo().alert();
            LOGGER.info("Accepting alert");
        } catch (Exception e) {
            LOGGER.error("acceptAlert: '{}', Root cause: {}", e.getMessage(), e.getMessage());
        }
    }

    public void dismissAlert() {
        try {
            LOGGER.info("Dismissing alert");
            driver.switchTo().alert().dismiss();
            LOGGER.info("Dismissing alert");
        } catch (Exception e) {
            LOGGER.error("dismissAlert: '{}', Root cause: {}", e.getMessage(), e.getMessage());
        }
    }

    public void getTextOnAlert() {
        try {
            LOGGER.info("getTextOnAlert");
            driver.switchTo().alert().getText();
            LOGGER.info("getTextOnAlert");
        } catch (Exception e) {
            LOGGER.error("getTextOnAlert: '{}', Root cause: {}", e.getMessage(), e.getMessage());
        }
    }

    public void sendKeysOnAlert(String text) {
        try {
            LOGGER.info("sendKeysOnAlert");
            driver.switchTo().alert().sendKeys(text);
            LOGGER.info("sendKeysOnAlert");
        } catch (Exception e) {
            LOGGER.error("sendKeysOnAlert: '{}', Root cause: {}", text, e.getMessage());
        }
    }

    public boolean waitForAlertVisible() {
        try {
            LOGGER.info("waitForAlertVisible");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            if (alert != null) {
                LOGGER.info("waitForAlertVisible");
                return true;
            }
            LOGGER.error("waitForAlertVisible: Alert not present");
        } catch (Exception e) {
            LOGGER.error("waitForAlertVisible: '{}', Root cause: {}", e.getMessage(), e.getMessage());
        }
        return false;
    }

    public boolean waitForAlertVisible(int... timeOut) {
        int waitTime = timeOut.length > 0 ? timeOut[0] : DEFAULT_TIMEOUT;
        try {
            LOGGER.info("waitForAlertVisible");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            if (alert != null) {
                LOGGER.info("waitForAlertVisible");
                return true;
            }
        } catch (Exception e) {
            LOGGER.error("waitForAlertVisible: '{}', Root cause: {}", e.getMessage(), e.getMessage());
        }
        return false;
    }

    public void switchToIframe(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("switchToIframe: '{}'", locator);
            driver.switchTo().frame(element);
            LOGGER.info("switchToIframe: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("switchToIframe: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void press_CTRL_A(String locator) {
        WebElement element = findWebElement(locator);
        String osName = System.getProperty("os.name");
        try {
            LOGGER.info("pressing ctrl A on web element located by: '{}'", locator);
            // element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
            if (osName.toLowerCase().contains("mac")) {
                element.sendKeys(Keys.chord(Keys.COMMAND, "a"));
            } else {
                element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
            }
            LOGGER.info("pressed CTRL A on web element located by: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to press CTRL A: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void copy(String locator) {
        WebElement element = findWebElement(locator);
        String osName = System.getProperty("os.name");
        try {
            LOGGER.info("pressing ctrl C on web element located by: '{}'", locator);
//            Actions actions = new Actions(driver);
//            Action action = actions.moveToElement(element).click().keyDown(Keys.CONTROL).keyDown("a").keyUp("a").keyDown("c").keyUp("c").keyUp(Keys.CONTROL).build();
//            action.perform();
            //element.sendKeys(Keys.chord(Keys.CONTROL, "a", "c"));
            if (osName.toLowerCase().contains("mac")) {
                element.sendKeys(Keys.chord(Keys.COMMAND, "c"));
            } else {
                element.sendKeys(Keys.chord(Keys.CONTROL, "c"));
            }
            LOGGER.info("pressed CTRL C on web element located by: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to press CTRL C: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void paste(String locator) {
        WebElement element = findWebElement(locator);
        String osName = System.getProperty("os.name");
        try {
            LOGGER.info("pressing ctrl V on web element located by: '{}'", locator);
            //element.sendKeys(Keys.chord(Keys.CONTROL, "v"));
            if (osName.toLowerCase().contains("mac")) {
                element.sendKeys(Keys.chord(Keys.COMMAND, "v"));
            } else {
                element.sendKeys(Keys.chord(Keys.CONTROL, "v"));
            }
            LOGGER.info("pressed ctrl V on web element located by: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to press ctrl V: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void mouseOver(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("mouseOver on web element located by: '{}'", locator);
            Actions action = new Actions(driver);
            action.moveToElement(element).build().perform();
            LOGGER.info("mouseOver on web element located by: '{}'", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to mouseOver: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void clickOffset(String locator, int xOffset, int yOffset) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("clicking Offset on web element located by: {} with offset x: {} and y:{}", locator, xOffset, yOffset);
            Actions action = new Actions(driver);
            action.moveToElement(element, xOffset, yOffset).build().perform();
            LOGGER.info("clicked Offset on web element located by:  {} with offset x: {} and y:{}", locator, xOffset, yOffset);
        } catch (Exception e) {
            LOGGER.error("Failed to click Offset: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void clickOffset(WebElement element, int xOffset, int yOffset) {
        try {
            LOGGER.info("clicking Offset on web element located by: {} with offset x: {} and y:{}", element, xOffset, yOffset);
            Actions action = new Actions(driver);
            action.moveToElement(element, xOffset, yOffset).build().perform();
            LOGGER.info("clicked Offset on web element located by:  {} with offset x: {} and y:{}", element, xOffset, yOffset);
        } catch (Exception e) {
            LOGGER.error("Failed to click Offset: '{}', Root cause: {}", element, e.getMessage());
        }
    }

    public void dragAndDrop(String sourceLocator, String targetLocator) {
        WebElement sourceElement = findWebElement(sourceLocator);
        WebElement targetElement = findWebElement(targetLocator);
        try {
            LOGGER.info("dragging And Dropping on web element located by: {} to web element located by {}", sourceLocator, targetLocator);
            Actions action = new Actions(driver);
            action.dragAndDrop(sourceElement, targetElement).build().perform();
            LOGGER.info("dragAndDrop on web element located by: {} to web element located by {}", sourceLocator, targetLocator);
        } catch (Exception e) {
            LOGGER.error("Failed to dragAndDrop: '{}', Root cause: {}", sourceLocator, e.getMessage());
        }
    }

    public void enhancedClick(String locator) {
        WebElement element = findWebElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        try {
            LOGGER.info("clicking using JavaScript on web element located by: {}", locator);
            js.executeScript("arguments[0].click();", element);
            LOGGER.info("clicked using JavaScript on web element located by: {}", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to javaScriptClick: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void enhancedClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        try {
            LOGGER.info("Clicking using JavaScript on web element: {}", element);
            js.executeScript("arguments[0].click();", element);
            LOGGER.info("Clicked using JavaScript on web element: {}", element);
        } catch (Exception e) {
            LOGGER.error("Failed to javaScriptClick on element: '{}', Root cause: {}", element, e.getMessage());
        }
    }

    public void scrollIntoView(String locator) {
        WebElement element = findWebElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        try {
            LOGGER.info("scrolling into view on web element located by: {}", locator);
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            LOGGER.info("scrolling into view on web element located by: {}", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to scroll into: '{}', Root cause: {}", locator, e.getMessage());
        }
    }

    public void scrollIntoView(WebElement webElement) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        try {
            LOGGER.info("scrolling into view on web element located by: {}", webElement);
            js.executeScript("arguments[0].scrollIntoView(true);", webElement);
            LOGGER.info("scrolling into view on web element located by: {}", webElement);
        } catch (Exception e) {
            LOGGER.error("Failed to scroll into: '{}', Root cause: {}", webElement, e.getMessage());
        }
    }

    public void scrollToElementAtCenterOfPage(String locator) {
        WebElement element = findWebElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        try {
            LOGGER.info("scrolling into view on web element located by: '{}' at the center of page", locator);
            int xOffset = element.getLocation().getX();
            int yOffset = element.getLocation().getY();
            int height = driver.manage().window().getSize().getHeight();
            js.executeScript("window.scrollTo(" + xOffset + ", " + (yOffset - height / 2) + ");");
            LOGGER.info("Scrolled into view on web element located by: '{}' at the center of page", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to scroll into view on web element located by: '{}' at the center of page. Root cause: {}", locator, e.getMessage());
        }
    }

    public Object executeJavascript(String script, Object... args) {
        try {
            LOGGER.info("Executing script: {}", script);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            Object returnValue = js.executeScript(script, args);
            LOGGER.info("Executed script: {}", script);
            return returnValue;
        } catch (Exception e) {
            LOGGER.error("Failed to execute script: '{}', Root cause: {}", script, e.getMessage());
        }
        return null;
    }

    @Attachment(value = "Page Screenshot", type = "image/png")
    public byte[] takeScreenshot() {
        try {
            LOGGER.info("Taking screenshot");
            byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            if (image != null) {
                LOGGER.info("Taking screenshot successful");
                return image;
            }
            LOGGER.info("Taking screenshot failed");
        } catch (Exception e) {
            LOGGER.error("Failed to take screenshot: '{}', Root cause: {}", e.getMessage(), e.getMessage());
        }
        return null;
    }

    @Attachment(value = "Page Screenshot", type = "image/png")
    public byte[] takeScreenShortAndHighlight(String locator) {
        WebElement element = findWebElement(locator);
        try {
            LOGGER.info("Taking screenshot");
            String originalStyle = element.getAttribute("style");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;')", element);
            byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;')", element, originalStyle);
            if (image != null) {
                LOGGER.info("Taking screenshot successful");
                return image;
            }
            LOGGER.info("Taking screenshot failed");
        } catch (Exception e) {
            LOGGER.error("Failed to take screenshot: '{}', Root cause: {}", e.getMessage(), e.getMessage());
        }
        return null;
    }

    @Attachment(value = "Page Screenshot", type = "image/png")
    public byte[] takeScreenShortAndHighlight(WebElement element) {
        try {
            LOGGER.info("Taking screenshot");
            String originalStyle = element.getAttribute("style");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;')", element);
            delayInSeconds(2);
            byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;')", element, originalStyle);
            delayInSeconds(3);
            if (image != null) {
                LOGGER.info("Taking screenshot successful");
                return image;
            }
            LOGGER.info("Taking screenshot failed");
        } catch (Exception e) {
            LOGGER.error("Failed to take screenshot: '{}', Root cause: {}", e.getMessage(), e.getMessage());
        }
        return null;
    }

}
