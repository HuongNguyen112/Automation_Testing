package com.automation.exercise.tests;

import com.automation.exercise.common.helper.FileHelper;
import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.Users;
import org.testng.annotations.*;
import org.testng.log4testng.Logger;

import java.io.File;

public class BaseTest {
    private WebUI webUI;
    private final String BROWSER = "Chrome";
    private final String URL = "https://demoqa.com/webtables";
    protected Users objUsers;
    private static final Logger logger = Logger.getLogger(BaseTest.class);
    private static final String ALLURE_RESULTS_FOLDER = System.getProperty("user.dir") + File.separator + "target" + File.separator + "allure-results";
    private static final String DATA_FOLDER = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "data";
    private String dataFilePath;

    public BaseTest() {

    }

    public void setDataFilePath(String dataFilePath) {
        this.dataFilePath = DATA_FOLDER + File.separator + dataFilePath + ".json";
    }

    private  String getDataFilePath() {
        return dataFilePath;
    }

    public String findTestData(String key) {
        return FileHelper.getValueFromJsonFile(getDataFilePath(), key);
    }

    @BeforeSuite
    public void beforeSuite() {
        logger.info("============================Starting test suite=========================");
        webUI = new WebUI();
        FileHelper.deleteFolder(ALLURE_RESULTS_FOLDER);
    }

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
