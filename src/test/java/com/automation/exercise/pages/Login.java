package com.automation.exercise.pages;

import com.automation.exercise.common.keyword.WebUI;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Login extends BasePage {
    private static final Logger LOGGER = LoggerFactory.getLogger(Login.class);

    public Login(WebUI webUI) {
        super(webUI);
        setRepoFile(Login.class.getSimpleName());
    }

    @Step("Input user Id")
    public void inputUserId(String userId) {
        webUI.type(findTestObject("TXT_USER_ID"), userId);
        //webUI.takeScreenShortAndHighlight("TXT_USER_ID");
    }

    @Step("Input user password")
    public void inputPassword(String password) {
        webUI.type(findTestObject("TXT_USER_PASSWORD"), password);
        //webUI.takeScreenShortAndHighlight("TXT_USER_PASSWORD");
    }

    @Step("CLick login button")
    public void clickLoginButton() {
        //webUI.takeScreenShortAndHighlight("BTN_LOGIN");
        webUI.click(findTestObject("BTN_LOGIN"));
        //webUI.takeScreenShortAndHighlight("BTN_LOGIN");
    }

    @Step("Login with userid: {0}, and password: {0}")
    public Manager loginGuru99BankWith(String userId, String password) {
        inputUserId(userId);
        inputPassword(password);
        clickLoginButton();
        return new Manager(webUI);
    }

    @Step("Click Here link")
    public EmailInputting clickHereLink() {
        //webUI.takeScreenShortAndHighlight("LNK_HERE");
        webUI.click(findTestObject("LNK_HERE"));
        //webUI.takeScreenShortAndHighlight("LNK_HERE");
        return new EmailInputting(webUI);
    }
}
