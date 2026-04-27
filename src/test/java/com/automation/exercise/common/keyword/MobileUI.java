package com.automation.exercise.common.keyword;

import com.google.common.collect.ImmutableList;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.ElementOption;
import io.cucumber.java.an.E;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.appium.java_client.ios.IOSDriver;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class MobileUI {
    private static final Logger LOGGER = LoggerFactory.getLogger(MobileUI.class);
    private AppiumDriver appiumDriver;
    private final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private final int DEFAULT_TIMEOUT = 30;
    private AppiumDriverLocalService service;

    public void startApplication(String platformName, String app) {
        startAppiumServer();
        try {
            LOGGER.info("Starting Mobile UI: {}", app);
            DesiredCapabilities dc = new DesiredCapabilities();
            if (platformName.equals("android")) {
                dc.setCapability("platformName", "Android");
                //dc.setCapability("appium:platformVersion", "12");
                dc.setCapability("appium:udid", "R58N52WCZ4R");
                dc.setCapability("appium:deviceName", "Android Device");
                dc.setCapability("appium:automationName", "UiAutomator2");
                //dc.setCapability("appium:app", app);
                dc.setCapability("appium:app", "C:/Users/NGHIA/Downloads/android.wdio.native.app.v2.2.0.apk");
                dc.setCapability("appium:uiautomator2ServerInstallTimeout", 60000);
                dc.setCapability("appium:noReset", false);
                dc.setCapability("appium:ensureWebviewsHavePages", true);
                dc.setCapability("appium:nativeWebScreenshot", true);
                dc.setCapability("appium:newCommandTimeout", 3600);
                dc.setCapability("appium:connectHardwareKeyboard", true);
                appiumDriver = new AndroidDriver(getAppiumUrl(), dc);

            } else {
                dc.setCapability("platformName", "iOS");
                dc.setCapability("appium:platformVersion", "16.7.11");
                dc.setCapability("appium:udid", "R58N52WCZ4R");
                dc.setCapability("appium:automationName", "XCUITest");
                dc.setCapability("appium:app", "C:/Users/NGHIA/Downloads/android.wdio.native.app.v2.2.0.apk");
                dc.setCapability("appium:uiautomator2ServerInstallTimeout", 60000);
                dc.setCapability("appium:noReset", false);
                dc.setCapability("appium:ensureWebviewsHavePages", true);
                dc.setCapability("appium:nativeWebScreenshot", true);
                dc.setCapability("appium:newCommandTimeout", 3600);
                dc.setCapability("appium:connectHardwareKeyboard", true);
                appiumDriver = new IOSDriver(getAppiumUrl() , dc);

            }
            LOGGER.info("Mobile UI started: {}", appiumDriver);
        } catch (Exception e) {
            LOGGER.error("Failed to start Mobile UI: {}", app, e.getMessage());
        }
    }

    public void closeApplication() {
        try {
            LOGGER.info("Closing Mobile UI: {}", appiumDriver);
            appiumDriver.quit();
            LOGGER.info("Mobile UI closed: {}", appiumDriver);
        } catch (Exception e) {
            LOGGER.error("Failed to close Mobile UI: {}", appiumDriver, e.getMessage());
        }
        stopAppiumServer();
    }

    public WebElement findMobileUIElement(String locator, int... timeout) {
        int waitTime = timeout.length > 0 ? timeout[0] : DEFAULT_TIMEOUT;
        try {
            LOGGER.info("Finding Mobile UI element: {}", locator);
            Wait<WebDriver> wait = new WebDriverWait(appiumDriver, Duration.ofSeconds(waitTime));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locator)));
            LOGGER.info("Mobile UI element found: {}", element);
            return element;
        } catch (Exception e) {
            LOGGER.error("Failed to find Mobile UI element: {}", locator, e.getMessage());
        }
        return null;
    }

    public void click(String locator, int... timeout) {
        WebElement element = findMobileUIElement(locator, timeout);
        try {
            LOGGER.info("Clicking on Mobile UI element: {}", locator);
            element.click();
            LOGGER.info("Mobile UI clicked: {}", element);
        } catch (Exception e) {
            LOGGER.error("Failed to click on Mobile UI element: {}", locator, e.getMessage());
        }
    }

    public void sendKeys(String locator, String value, int... timeout) {
        WebElement element = findMobileUIElement(locator, timeout);
        try {
            LOGGER.info("Sending keys on Mobile UI element: {}", locator);
            element.sendKeys(value);
            LOGGER.info("Mobile UI sent: {}", element);
        } catch (Exception e) {
            LOGGER.error("Failed to send keys on Mobile UI element: {}", locator, e.getMessage());
        }
    }

    public boolean verifyElementText(String locator, String expectedText) {
        WebElement element = findMobileUIElement(locator, DEFAULT_TIMEOUT);
        try {
            LOGGER.info("Verifying element text: {}", locator);
            String actualText = element.getText();
            if (element.getText().equals(expectedText)) {
                LOGGER.info("Expected text: '{}' and Actual text '{}' are the same", expectedText, actualText);
                return true;
            }
            LOGGER.error("Expected text: '{}' and Actual text '{}' are not the same", expectedText, actualText);
        } catch (Exception e) {
            LOGGER.error("Failed to verify element text: {}", locator, e.getMessage());
        }
        return false;
    }

    public boolean waitForElementVisible(String locator, int... timeout) {
        int waitTime = timeout.length > 0 ? timeout[0] : DEFAULT_TIMEOUT;
        try {
            LOGGER.info("Waiting for Mobile UI element: {} to be visible", locator);
            Wait<WebDriver> wait = new WebDriverWait(appiumDriver, Duration.ofSeconds(waitTime));
            WebElement we = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
            if (we != null) {
                LOGGER.info("Mobile UI element located by: {} is visible", we);
                return true;
            }
            LOGGER.error("Mobile UI element located by: {} is not visible", locator);
        } catch (Exception e) {
            LOGGER.error("Failed to wait for Mobile UI element: {} visible", locator, e.getMessage());
        }
        return false;
    }

    public void swipe(Point start, Point end) {
        try {
            LOGGER.info("Swiping from '{}, {}' to '{}, {}''", start.x, start.y, end.x, end.y);
            boolean isAndroid = appiumDriver instanceof AndroidDriver;
            Duration duration = Duration.ofMillis(500);
            PointerInput input = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
            Sequence swipe = new Sequence(input, 0);
            swipe.addAction(input.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), start.x,
                    start.y));
            swipe.addAction(input.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            if (isAndroid) {
                duration = duration.dividedBy(3);
            } else {
                swipe.addAction(new Pause(input, duration));
                duration = Duration.ZERO;
            }
            swipe.addAction(input.createPointerMove(duration, PointerInput.Origin.viewport(), end.x,
                    end.y));
            swipe.addAction(input.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            appiumDriver.perform(ImmutableList.of(swipe));
            LOGGER.info("Swiped from '{}, {}' to '{}, {}''", start.x, start.y, end.x, end.y);
        } catch (Exception e) {
            LOGGER.error("Failed to swipe from '{}, {}' to '{}, {}''. Root cause: {}", start.x, start.y,
                    end.x, end.y, e.getMessage());
        }
    }

    public void scroll(ScrollDirection scrollDirection) {
        try {
            LOGGER.info("Scrolling '{}'", scrollDirection.toString());
            Dimension size = appiumDriver.manage().window().getSize();
            Point midPoint = new Point(size.width / 2, size.height / 2);
            int top = midPoint.y - (int) ((size.height * 0.8) * 0.5);
            int bottom = midPoint.y + (int) ((size.height * 0.8) * 0.5);
            int left = midPoint.x - (int) ((size.width * 0.8) * 0.5);
            int right = midPoint.x + (int) ((size.width * 0.8) * 0.5);
            switch (scrollDirection) {
                case DOWN:
                    swipe(new Point(midPoint.x, bottom), new Point(midPoint.x, top));
                    break;
                case UP:
                    swipe(new Point(midPoint.x, top), new Point(midPoint.x, bottom));
                    break;
                case LEFT:
                    swipe(new Point(left, midPoint.y), new Point(right, midPoint.y));
                    break;
                case RIGHT:
                    swipe(new Point(right, midPoint.y), new Point(left, midPoint.y));
                    break;
            }
            LOGGER.info("Scrolled '{}'", scrollDirection);
        } catch (Exception e) {
            LOGGER.error("Failed to scroll '{}'. Root cause: {}", scrollDirection.toString(),
                    e.getMessage());
        }
    }

    public void scroll(String locator, ScrollDirection scrollDirection) {
        WebElement we = findMobileUIElement(locator);
        try {
            LOGGER.info("Scrolling '{}' web element located by '{}'", scrollDirection.toString(),
                    locator);
            Dimension size = appiumDriver.manage().window().getSize();
            int top = we.getLocation().y - (int) ((size.height * 0.8) * 0.5);
            int bottom = we.getLocation().y + (int) ((size.height * 0.8) * 0.5);
            int left = we.getLocation().x - (int) ((size.width * 0.8) * 0.5);
            int right = we.getLocation().x + (int) ((size.width * 0.8) * 0.5);
            switch (scrollDirection) {
                case DOWN:
                    swipe(new Point(we.getLocation().x, bottom), new Point(we.getLocation().x, top));
                    break;
                case UP:
                    swipe(new Point(we.getLocation().x, top), new Point(we.getLocation().x, bottom));
                    break;
                case LEFT:
                    swipe(new Point(left, we.getLocation().y), new Point(right, we.getLocation().y));
                    break;
                case RIGHT:
                    swipe(new Point(right, we.getLocation().y), new Point(left, we.getLocation().y));
                    break;
            }
            LOGGER.info("Scrolled '{}' web element located by '{}'", scrollDirection, locator);
        } catch (Exception e) {
            LOGGER.error("Failed to scroll '{}' web element located by '{}'. Root cause: {}",
                    scrollDirection.toString(), locator, e.getMessage());
        }
    }

    public void delayInSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
            LOGGER.info("Delayed in seconds: {}", seconds);
        } catch (Exception e) {
            LOGGER.error("Failed to delay in seconds: {}", e.getMessage());
        }
    }

    public void delayInMiliseconds(int miliseconds) {
        try {
            Thread.sleep(miliseconds);
            LOGGER.info("Delayed in miliseconds: {}", miliseconds);
        } catch (Exception e) {
            LOGGER.error("Failed to delay in miliseconds: {}", e.getMessage());
        }
    }

    public void tabOn(String locator) {
        WebElement we = findMobileUIElement(locator);
        try {
            LOGGER.info("Tabing on '{}'", locator);
            new TouchAction((PerformsTouchActions) appiumDriver).tap(TapOptions.tapOptions().withElement(ElementOption.element(we))).waitAction(WaitOptions.waitOptions(Duration.ofMillis(500))).perform();
            LOGGER.info("Tabed on '{}'", locator);

        } catch (Exception e) {
            LOGGER.error("Failed to tab on '{}'. Root cause: {}", locator, e.getMessage());
        }
    }

    public void startAppiumServer() {
        try {
            LOGGER.info("Starting appium server");
            service = AppiumDriverLocalService.buildService(new AppiumServiceBuilder().withIPAddress("127.0.0.1").usingAnyFreePort()
                    .usingDriverExecutable(new File("C:/Program Files/nodejs/node.exe"))
                    .withAppiumJS(new File("C:/Users/NGHIA/AppData/Roaming/npm/node_modules/appium/build/lib/main.js")));
            service.start();
            LOGGER.info("Started appium server");
        } catch (Exception e) {
            LOGGER.error("Failed to start appium server. Root cause: {}", e.getMessage());
        }
    }

    public void stopAppiumServer() {
        try {
            LOGGER.info("Stopping appium server");
            service.stop();
            LOGGER.info("Stopped appium server");
        } catch (Exception e) {
            LOGGER.error("Failed to stop appium server. Root cause: {}", e.getMessage());
        }
    }

    private URL getAppiumUrl() {
        try {
            LOGGER.info("Getting appium url");
            URL url = service.getUrl();
            return url;
        } catch (Exception e) {
            LOGGER.error("Failed to get appium url. Root cause: {}", e.getMessage());
        }
        return null;
    }
}
