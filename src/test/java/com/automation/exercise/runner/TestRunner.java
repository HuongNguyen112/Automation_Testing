package com.automation.exercise.runner;

import com.automation.exercise.common.helper.FileHelper;
import com.automation.exercise.driver.DriverManager;
import io.cucumber.java.AfterStep;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;

@Test
@CucumberOptions(
        features = {"src/test/resources/features"},
        glue = {"com.automation.exercise.steps"},
        tags = "@nc001",
        plugin = {"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm", "pretty"}
)

public class TestRunner extends AbstractTestNGCucumberTests {
    private static final Logger LOGGER = LoggerFactory.getLogger(TestRunner.class);
    private static final String ALLURE_RESULTS_FOLDER = System.getProperty("user.dir") + File.separator + "target" +
            File.separator + "allure-results";
    @Parameters({"browser","url"})
    @BeforeTest
    public void setUpTestNG(String browser, String url) {
        LOGGER.info("=====================Before Suite=====================");
        DriverManager.setBrowser(browser);
        DriverManager.setUrl(url);
        FileHelper.deleteFolder(ALLURE_RESULTS_FOLDER);
    }
    @AfterTest
    public void afterSuite() {
        LOGGER.info("=====================After Suite=====================");
    }
}
