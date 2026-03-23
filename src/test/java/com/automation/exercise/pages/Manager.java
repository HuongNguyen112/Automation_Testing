package com.automation.exercise.pages;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.components.LeftMenu;
import io.qameta.allure.Step;

public class Manager extends BasePage {
    public Manager(WebUI webUI) {
        super(webUI);
        setRepoFile(Manager.class.getSimpleName());
    }

//    @Step("Click new Customer tab")
//    public NewCustomer goToCustomerTab() {
//        webUI.takeScreenShortAndHighlight("LNK_NEW_CUSTOMER");
//        webUI.click(findTestObject("LNK_NEW_CUSTOMER"));
//        webUI.delayInSeconds(2);
//        webUI.takeScreenShortAndHighlight("LNK_NEW_CUSTOMER");
//        return new NewCustomer(webUI);
//    }

    public LeftMenu leftMenu(){
        return new LeftMenu(webUI);
    }

}
