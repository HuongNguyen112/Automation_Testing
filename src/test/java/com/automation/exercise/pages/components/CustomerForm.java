package com.automation.exercise.pages.components;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;

public class CustomerForm extends BasePage {
    public CustomerForm(WebUI webUI) {
        super(webUI);
        setRepoFile(CustomerForm.class.getSimpleName());
    }

    @Step("Input Customer name")
    public void inputCustomerName(String customerName) {
        if (customerName.isEmpty()) {
            webUI.type(findTestObject("TXT_CUSTOMER_NAME"), Keys.chord(Keys.TAB));
        } else {
            webUI.type(findTestObject("TXT_CUSTOMER_NAME"), customerName);
            webUI.takeScreenShortAndHighlight("TXT_CUSTOMER_NAME");
        }
        webUI.takeScreenShortAndHighlight("TXT_CUSTOMER_NAME");
    }

}
