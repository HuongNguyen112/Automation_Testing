package com.automation.exercise.steps;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.Manager;
import com.automation.exercise.pages.NewCustomer;
import io.cucumber.java.en.When;

public class BaseSteps {
//    protected static WebUI webUI;
//    public BaseSteps() {
//        webUI = new WebUI();
//    }
//    protected static Manager objManager;
//    protected static NewCustomer objNewCustomer;


    protected TestContext testContext;
    public BaseSteps(TestContext testContext){
        this.testContext = testContext;
    }

}
