package com.automation.exercise.tests;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.Users;
import org.testng.annotations.*;
import org.testng.log4testng.Logger;

public class BaseTest {
    private WebUI webUI;
    private final String BROWSER = "Chrome";
    private final String URL = "https://demoqa.com/webtables";
    protected Users objUsers;
    private final Logger logger = Logger.getLogger(BaseTest.class);

    @BeforeTest
    @Parameters(value = {"browser", "url"})
    public void beforeTest(String browser, String url) {
        logger.info("===================Before Test==================");
        webUI = new WebUI();
        objUsers = new Users(webUI);
        webUI.openBrowser(BROWSER, URL);
        webUI.maximizeWindow();
    }

    @BeforeMethod
    public void beforeMethod() {
        logger.info("================================ Start method ==================================");
    }

    @AfterMethod
    public void tearDown() {
        logger.info("================================== Tear down ===================================");
    }

    @AfterTest
    public void afterTest() {
        webUI.closeBrowser();
    }
}
