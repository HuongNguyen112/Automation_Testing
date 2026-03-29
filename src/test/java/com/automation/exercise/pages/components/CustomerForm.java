package com.automation.exercise.pages.components;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.BasePage;
import io.qameta.allure.Step;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.Keys;

public class CustomerForm extends BasePage {
    public CustomerForm(WebUI webUI) {
        super(webUI);
        setRepoFile(CustomerForm.class.getSimpleName());
    }

    @Step("Input Customer name")
    public void inputCustomerName(String customerName) {
        if (customerName.equals("{EMPTY}") || customerName.isEmpty()) {
            webUI.type(findTestObject("TXT_CUSTOMER_NAME"), Keys.chord(Keys.TAB));
        } else {
            if(customerName.contains("{SPACE}")) {
                customerName = StringUtils.replace(customerName, "{SPACE}", " ");
            }
            webUI.type(findTestObject("TXT_CUSTOMER_NAME"), customerName);
           // webUI.takeScreenShortAndHighlight("TXT_CUSTOMER_NAME");
        }
        //webUI.takeScreenShortAndHighlight("TXT_CUSTOMER_NAME");
    }

}
