package com.automation.exercise.pages.components;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.BasePage;
import com.automation.exercise.pages.EditCustomer;
import com.automation.exercise.pages.NewCustomer;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class LeftMenu extends BasePage {
    public LeftMenu(WebUI webUI) {
        super(webUI);
        setRepoFile(LeftMenu.class.getSimpleName());
    }
    @Step("Click new Customer tab")
    public NewCustomer goToCustomerTab() {
        //webUI.takeScreenShortAndHighlight("LNK_NEW_CUSTOMER");
        webUI.click(findTestObject("LNK_NEW_CUSTOMER"));
        //webUI.takeScreenShortAndHighlight("LNK_NEW_CUSTOMER");
        return new NewCustomer(webUI);
    }
    @Step("Click Edit Customer tab")
    public EditCustomer goToEditCustomerTab() {
      //  webUI.takeScreenShortAndHighlight("LNK_EDIT_CUSTOMER");
        webUI.click(findTestObject("LNK_EDIT_CUSTOMER"));
       // webUI.takeScreenShortAndHighlight("LNK_EDIT_CUSTOMER");
        return new EditCustomer(webUI);
    }

}
