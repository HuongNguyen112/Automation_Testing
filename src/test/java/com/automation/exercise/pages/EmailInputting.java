package com.automation.exercise.pages;

import com.automation.exercise.common.keyword.WebUI;
import io.qameta.allure.Step;

public class EmailInputting extends BasePage{
    public EmailInputting(WebUI webUI) {
        super(webUI);
        setRepoFile(EmailInputting.class.getSimpleName());
    }

    @Step("Input Email")
    public void inputEmail(String email){
        webUI.type(findTestObject("TXT_EMAIL"), email);
        //webUI.takeScreenShortAndHighlight("TXT_EMAIL");
    }

    @Step("Clike submit button")
    public AccessAccount clickSubmitButton(){
        //webUI.takeScreenShortAndHighlight("BTN_SUBMIT");
        webUI.click(findTestObject("BTN_SUBMIT"));
        //webUI.takeScreenShortAndHighlight("BTN_SUBMIT");
        return new AccessAccount(webUI);
    }
}
