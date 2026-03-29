package com.automation.exercise.steps;
import static org.testng.Assert.assertTrue;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertTrue;

public class NewCustomerSteps extends BaseSteps {
    public NewCustomerSteps(TestContext testContext){
        super(testContext);
    }
    @When("I enter customer name as {string}")
    public void enterCustomerName(String customerName) {
        testContext.objNewCustomer.customerForm().inputCustomerName(customerName);
    }

    @Then("I should see an error message as {string}")
    public void shouldShowCustomerNameErrorMessage(String errorMessage) {
        assertTrue(testContext.objNewCustomer.shouldShowCustomerNameError(errorMessage));
    }




}
