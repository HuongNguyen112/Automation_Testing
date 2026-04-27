package com.automation.exercise.tests;

import com.automation.exercise.common.keyword.MobileUI;
import com.automation.exercise.common.keyword.ScrollDirection;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class MobileUiDemo {
    private static final String TAB_LOGIN = "//android.widget.Button[@content-desc=\"Login\"]";
    private static final String BTN_EMAIL = "//android.widget.EditText[@content-desc=\"input-email\"]";
    private static final String BTN_PASS = "//android.widget.EditText[@content-desc=\"input-password\"]";
    private static final String BTN_LOGIN = "//android.view.ViewGroup[@content-desc=\"button-LOGIN\"]";
    private static final String LBL_EMAIL_ERROR_MESSAGE = "//android.widget.EditText[@content-desc=\"input-email\"]/parent::android.view.ViewGroup/following-sibling::android.widget.TextView[1]";
    private static final String LBL_PASSWORD_ERROR_MESSAGE = "//android.widget.EditText[@content-desc=\"input-password\"]/parent::android.view.ViewGroup/following-sibling::android.widget.TextView[1]";

    @Test
    public void TC01_android_test() {
        MobileUI mobileUI = new MobileUI();
        mobileUI.startApplication("android", "C:\\Users\\NGHIA\\OneDrive\\Documents\\AutoRelearn\\Automation_Testing\\apps\\android.wdio.native.app.v2.2.0.apk");
        mobileUI.click(TAB_LOGIN, 20);
        mobileUI.sendKeys(BTN_EMAIL, "test@gmail.");
        mobileUI.sendKeys(BTN_PASS, "123456");
        mobileUI.click(BTN_LOGIN, 20);
        assertTrue(mobileUI.verifyElementText(LBL_EMAIL_ERROR_MESSAGE, "Please enter a valid email address"));
        assertTrue(mobileUI.verifyElementText(LBL_PASSWORD_ERROR_MESSAGE, "Please enter at least 8 characters"));
        mobileUI.closeApplication();
    }

    @Test
    public void TC02_android_scroll_test() {
        MobileUI mobileUI = new MobileUI();
        mobileUI.startApplication("android", "C:\\Users\\NGHIA\\OneDrive\\Documents\\AutoRelearn\\Automation_Testing\\apps\\android.wdio.native.app.v2.2.0.apk");
        mobileUI.click("//android.widget.Button[@content-desc=\"Webview\"]");
        mobileUI.delayInSeconds(10);
        mobileUI.waitForElementVisible("//android.view.View[@text=\"WebdriverIO\"]");
        mobileUI.scroll("//android.view.View[@text=\"WebdriverIO\"]",ScrollDirection.DOWN);
        //mobileUI.scroll(ScrollDirection.DOWN);
        mobileUI.delayInSeconds(10);
        mobileUI.closeApplication();
    }

    @Test
    public void TC03_android_swipe_test() {
        MobileUI mobileUI = new MobileUI();
        mobileUI.startApplication("android", "C:\\Users\\NGHIA\\OneDrive\\Documents\\AutoRelearn\\Automation_Testing\\apps\\android.wdio.native.app.v2.2.0.apk");
        mobileUI.click("//android.widget.Button[@content-desc=\"Swipe\"]");
        mobileUI.waitForElementVisible("(//android.view.ViewGroup[@content-desc=\"card\"])[1]");
        mobileUI.scroll("(//android.view.ViewGroup[@content-desc=\"card\"])[1]", ScrollDirection.RIGHT);
        mobileUI.scroll("(//android.view.ViewGroup[@content-desc=\"card\"])[2]", ScrollDirection.LEFT);
        mobileUI.closeApplication();

    }
}
//appium --port 4723
//scrcpy -s R58N52WCZ4R

//slot2 1h37