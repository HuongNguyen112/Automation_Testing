package com.automation.exercise.steps;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.Login;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends TestContext{
    TestContext testContext;
    public Hooks(TestContext testContext){
        this.testContext = testContext;
    }
    @Before
    public void setUp(){
        testContext.webUI = new WebUI();
        testContext.webUI.openBrowser("chrome", "https://demo.guru99.com/V4/");
        testContext.objLogin = new Login(testContext.webUI);
    }
    @After
    public void tearDown(){
        testContext.webUI.closeBrowser();
    }

}
