package com.automation.exercise.tests;

import com.automation.exercise.common.helper.FileHelper;
import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.AccessAccount;
import com.automation.exercise.pages.EmailInputting;
import com.automation.exercise.pages.Login;
import com.automation.exercise.pages.Users;
import org.testng.annotations.*;
import org.testng.log4testng.Logger;

import java.io.File;

public class Guru99BankBaseTest {
    private WebUI webUI;
    //private final String BROWSER = "Chrome";
    //private final String URL = "https://demo.guru99.com/V4/index.php";
    protected Login objLogin;
    private static final Logger logger = Logger.getLogger(BaseTest.class);
    private static final String ALLURE_RESULTS_FOLDER = System.getProperty("user.dir") + File.separator + "target" + File.separator + "allure-results";
    private static final String DATA_FOLDER = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "data";
    private String dataFilePath;
    private String url;
    protected String userId;
    protected String userPassword;

    public Guru99BankBaseTest() {

    }

    public void setDataFilePath(String dataFilePath) {
        this.dataFilePath = DATA_FOLDER + File.separator + dataFilePath + ".json";
    }

    private String getDataFilePath() {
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
        webUI.openBrowser(browser);
        webUI.maximizeWindow();
        this.url = url;
        objLogin = goToLoginPage();
        EmailInputting objectEmailInputting;
        AccessAccount objectAccessAccountInfo;
        objectEmailInputting = objLogin.clickHereLink();
        objectEmailInputting.inputEmail("test@gmailimator.com");
        objectAccessAccountInfo = objectEmailInputting.clickSubmitButton();
        userId = objectAccessAccountInfo.getUserId();
        userPassword = objectAccessAccountInfo.getPassword();
        objLogin = goToLoginPage();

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

    public Login goToLoginPage() {
        webUI.navigateToUrl(this.url);
        return new Login(webUI);
    }

}
