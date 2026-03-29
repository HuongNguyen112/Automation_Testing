package com.automation.exercise.steps;

import io.cucumber.java.en.When;

public class ManagerSteps extends BaseSteps{
    public ManagerSteps(TestContext testContext){
        super(testContext);
    }
//    @When("I navigate to the new customer page")
//    public void navigateToTheNewCustomerPage() {
//        testContext.objNewCustomer = testContext.objManager.leftMenu().goToCustomerTab();
//    }

    @When("^[A-za-z]?.* navigate to the new customer page")
    public void navigateToTheNewCustomerPage02() {
        testContext.objNewCustomer = testContext.objManager.leftMenu().goToCustomerTab();
    }
}
//2h4