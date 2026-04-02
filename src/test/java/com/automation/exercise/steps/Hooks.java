package com.automation.exercise.steps;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.driver.DriverManager;
import com.automation.exercise.pages.Login;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends TestContext {
    TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp() {
        String browser = DriverManager.getBrowser();
        String url = DriverManager.getUrl();

        testContext.webUI = new WebUI();
        testContext.webUI.openBrowser(browser, url);
        testContext.objLogin = new Login(testContext.webUI);
    }

    @After
    public void tearDown() {
        testContext.webUI.closeBrowser();
    }

}
