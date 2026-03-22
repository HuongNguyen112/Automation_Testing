package com.automation.exercise.pages;

import com.automation.exercise.common.keyword.WebUI;
import io.qameta.allure.Step;

public class AccessAccountInfo extends BasePage{
    public AccessAccountInfo(WebUI webUI) {
        super(webUI);
        setRepoFile(AccessAccountInfo.class.getSimpleName());
    }

    @Step("get user id")
    public String getUserId(){
        webUI.takeScreenShortAndHighlight("LBL_USER_ID");
        return webUI.getText(findTestObject("LBL_USER_ID"));
    }

    @Step("get user password")
    public String getPassword(){
        webUI.takeScreenShortAndHighlight("LBL_PASSWORD");
        return webUI.getText(findTestObject("LBL_PASSWORD"));
    }
}
