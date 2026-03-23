package com.automation.exercise.pages;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.components.CustomerForm;
import com.automation.exercise.pages.components.LeftMenu;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;

public class NewCustomer extends BasePage {
    public NewCustomer(WebUI webUI) {
        super(webUI);
        setRepoFile(NewCustomer.class.getSimpleName());
    }

    @Step("Move to left menu")
    public LeftMenu leftMenu(){
        return new LeftMenu(webUI);
    }

//    @Step("Input Customer name")
//    public void inputCustomerName(String customerName) {
//        if (customerName.isEmpty()) {
//            webUI.type(findTestObject("TXT_CUSTOMER_NAME"), Keys.chord(Keys.TAB));
//        } else {
//            webUI.type(findTestObject("TXT_CUSTOMER_NAME"), customerName);
//            webUI.takeScreenShortAndHighlight("TXT_CUSTOMER_NAME");
//        }
//        webUI.takeScreenShortAndHighlight("TXT_CUSTOMER_NAME");
//    }
//
//    @Step("Should show customer name error message: {0}")
//    public boolean shouldShowCustomerNameError(String expectedMessage) {
//        if (webUI.verifyElementText(findTestObject("LBL_CUSTOMER_NAME_ERROR_MESSAGE"), expectedMessage)) {
//            webUI.takeScreenShortAndHighlight("TXT_CUSTOMER_NAME_ERROR_MESSAGE");
//            return true;
//        }
//        webUI.takeScreenshot();
//        return false;
//    }

    public CustomerForm customerForm(){
        return new CustomerForm(webUI);
    }

    @Step("Should show customer name error message: {0}")
    public boolean shouldShowCustomerNameError(String expectedMessage) {
        if (webUI.verifyElementText(findTestObject("LBL_CUSTOMER_NAME_ERROR_MESSAGE"), expectedMessage)) {
            //webUI.takeScreenShortAndHighlight("TXT_CUSTOMER_NAME_ERROR_MESSAGE");
            return true;
        }
        webUI.takeScreenshot();
        return false;
    }
}
