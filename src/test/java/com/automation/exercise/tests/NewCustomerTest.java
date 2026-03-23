package com.automation.exercise.tests;

import com.automation.exercise.pages.AccessAccount;
import com.automation.exercise.pages.EmailInputting;
import com.automation.exercise.pages.Manager;
import com.automation.exercise.pages.NewCustomer;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class NewCustomerTest extends Guru99BankBaseTest {

    public NewCustomerTest(){
        setDataFilePath(NewCustomerTest.class.getSimpleName());
    }

    private Manager objectManager;
    private NewCustomer objectNewCustomer;

    @Test(description = "NC001: Name cannot be empty")
    public void NC001_Name_can_not_be_empty() {
        objectManager = objLogin.loginGuru99BankWith(userId, userPassword);
        objectNewCustomer = objectManager.leftMenu().goToCustomerTab();
        objectNewCustomer.customerForm().inputCustomerName(findTestData("NC001.customerName"));
        assertTrue(objectNewCustomer.shouldShowCustomerNameError(findTestData("NC001.expectedErrorMessage")));
    }

    @Test(description = "NC002: Name cannot numberic")
    public void NC002_Name_can_not_be_numberic() {
        objectNewCustomer.customerForm().inputCustomerName(findTestData("NC002.customerName"));
        assertTrue(objectNewCustomer.shouldShowCustomerNameError(findTestData("NC002.expectedErrorMessage")));
    }

    @Test(description = "NC003: Name cannot have special character")
    public void NC003_Name_can_not_have_special_character() {
        objectNewCustomer.customerForm().inputCustomerName(findTestData("NC003.customerName"));
        assertTrue(objectNewCustomer.shouldShowCustomerNameError(findTestData("NC003.expectedErrorMessage")));
    }

    @Test(description = "NC004: Name cannot have first character as blank space")
    public void NC004_Name_can_not_have_first_character_as_blank() {
        objectNewCustomer.customerForm().inputCustomerName(findTestData("NC004.customerName"));
        assertTrue(objectNewCustomer.shouldShowCustomerNameError(findTestData("NC004.expectedErrorMessage")));
    }
}
