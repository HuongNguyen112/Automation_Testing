package com.automation.exercise.steps;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.pages.Login;
import com.automation.exercise.pages.Manager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

//glue code
public class LoginSteps extends BaseSteps {
    public LoginSteps(TestContext testContext){
        super(testContext);
    }
   // private  final String URL = "https://demo.guru99.com/V4/";

    //cucumber expression
//    @Given("I open {string} browser and move to the Login page")
//    public void openBrowserAndMoveToTheLoginPage(String browser) {
//        testContext.webUI = new WebUI();
//        testContext.webUI.openBrowser(browser, URL);
//        //objLogin = new Login(webUI);
//
//    }


//    @When("I login to the application with user id {string} and password {string}")
//    public void loginGuruBank99With(String userid, String password) {
//        //Login objLogin = new Login(testContext.webUI);
//        testContext.objManager = testContext.objLogin.loginGuru99BankWith(userid, password);
//    }

    @When("^[A-Za-z]?.* login to the application with user id \"([^\"]*)\" and password \"([^\"]*)\"$")
    public void loginGuruBank99(String username, String password) {
        testContext.objManager = testContext.objLogin.loginGuru99BankWith(username, password);
    }

}
