package com.automation.exercise.steps;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.Login;
import com.automation.exercise.pages.Manager;
import com.automation.exercise.pages.NewCustomer;
import io.cucumber.java.en.When;

public class TestContext {
    public WebUI webUI;
    public Login objLogin;
    public Manager objManager;
    public NewCustomer objNewCustomer;

    public TestContext(){

    }
}
