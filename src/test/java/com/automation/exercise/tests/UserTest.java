package com.automation.exercise.tests;

import com.automation.exercise.common.keyword.WebUI;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.log4testng.Logger;

import java.util.List;

public class UserTest {
    private WebUI webUI;
    private final String BROWSER = "Chrome";
    private final String URL = "https://demoqa.com/webtables";
    private final Logger logger = Logger.getLogger(UserTest.class);

    private final String BTN_ADD = "//button[@id='addNewRecordButton']";
    private final String REGISTRATION_FORM_POPUP_TXT_FIRST_NAME = "//form[@id='userForm']//input[@id='firstName']";
    private final String REGISTRATION_FORM_POPUP_TXT_LAST_NAME = "//form[@id='userForm']//input[@id='lastName']";
    private final String REGISTRATION_FORM_POPUP_TXT_EMAIL = "//form[@id='userForm']//input[@id='userEmail']";
    private final String REGISTRATION_FORM_POPUP_TXT_AGE = "//form[@id='userForm']//input[@id='age']";
    private final String REGISTRATION_FORM_POPUP_TXT_SALARY = "//form[@id='userForm']//input[@id='salary']";
    private final String REGISTRATION_FORM_POPUP_TXT_DEPARTMENT = "//form[@id='userForm']//input[@id='department']";
    private final String REGISTRATION_FORM_POPUP_BTN_SUBMIT = "//button[@id='submit']";
    private final String USER_TABLE_LBL_FIRST_NAMES = "//div[@role='grid']//div[@role='gridcell'][1]";
    private final String USER_TABLE_LBL_LAST_NAMES = "//div[@role='grid']//div[@role='gridcell'][2]";
    private final String USER_TABLE_LBL_EMAILS = "//div[@role='grid']//div[@role='gridcell'][4]";
    private final String USER_TABLE_LBL_AGES = "//div[@role='grid']//div[@role='gridcell'][3]";
    private final String USER_TABLE_LBL_SALARIES = "//div[@role='grid']//div[@role='gridcell'][5]";
    private final String USER_TABLE_LSL_DEPARTMENTS = "//div[@role='grid']//div[@role='gridcell'][6]";
    private final String USER_TABLE_ICON_EDITS = "//div[@class='action-buttons']/span[starts-with(@id,'edit-record')]";
    private final String USER_TABLE_ICON_DELETES = "//div[@class='action-buttons']/span[starts-with(@id,'delete-record')]";


    @BeforeTest
    public void beforeTest() {
        webUI = new WebUI();
        webUI.openBrowser(BROWSER, URL);
        webUI.maximizeWindow();
    }

    @BeforeMethod
    public void beforeMethod() {
        logger.info("================================ Start method =======================================");
    }

    private void clickAddButton() {
        webUI.click(BTN_ADD);
    }

    private void inputFirstName(String firstName) {
        webUI.type(REGISTRATION_FORM_POPUP_TXT_FIRST_NAME, firstName);
    }

    private void inputLastName(String lastName) {
        webUI.type(REGISTRATION_FORM_POPUP_TXT_LAST_NAME, lastName);
    }

    private void inputEmail(String email) {
        webUI.type(REGISTRATION_FORM_POPUP_TXT_EMAIL, email);
    }

    private void inputAge(String age) {
        webUI.type(REGISTRATION_FORM_POPUP_TXT_AGE, age);
    }

    private void inputSalary(String salary) {
        webUI.type(REGISTRATION_FORM_POPUP_TXT_SALARY, salary);
    }

    private void inputDepartment(String department) {
        webUI.type(REGISTRATION_FORM_POPUP_TXT_DEPARTMENT, department);
    }

    private void submitButtonSubmit() {
        webUI.click(REGISTRATION_FORM_POPUP_BTN_SUBMIT);
    }

    private void addNewUser(String firstName, String lastName, String email, String age, String salary, String department) {
        clickAddButton();
        inputFirstName(firstName);
        inputLastName(lastName);
        inputEmail(email);
        inputAge(age);
        inputSalary(salary);
        inputDepartment(department);
        submitButtonSubmit();
    }

    private boolean shouldShowFirstName(String firstName) {
        List<WebElement> lblFirstName = webUI.findWebElements(USER_TABLE_LBL_FIRST_NAMES);
        for (WebElement element : lblFirstName) {
            String actualFirstName = webUI.getText(element);
            if (actualFirstName.equals(firstName)) {
                return true;
            }
        }
        return false;
    }

    private boolean shouldShowLastName(String lastName) {
        List<WebElement> lblLastName = webUI.findWebElements(USER_TABLE_LBL_LAST_NAMES);
        for (WebElement element : lblLastName) {
            String actualLastName = webUI.getText(element);
            if (actualLastName.equals(lastName)) {
                return true;
            }
        }
        return false;
    }

    private boolean shouldShowEmail(String email) {
        List<WebElement> lblEmail = webUI.findWebElements(USER_TABLE_LBL_EMAILS);
        for (WebElement element : lblEmail) {
            String actualEmail = webUI.getText(element);
            if (actualEmail.equals(email)) {
                return true;
            }
        }
        return false;
    }

    private boolean shouldShowAge(String age) {
        List<WebElement> lblAge = webUI.findWebElements(USER_TABLE_LBL_AGES);
        for (WebElement element : lblAge) {
            String actualAge = webUI.getText(element);
            if (actualAge.equals(age)) {
                return true;
            }
        }
        return false;
    }

    private boolean shouldShowSalary(String salary) {
        List<WebElement> lblSalary = webUI.findWebElements(USER_TABLE_LBL_SALARIES);
        for (WebElement element : lblSalary) {
            String actualSalary = webUI.getText(element);
            if (actualSalary.equals(salary)) {
                return true;
            }
        }
        return false;
    }

    private boolean shouldShowDepartment(String department) {
        List<WebElement> lblDepartment = webUI.findWebElements(USER_TABLE_LSL_DEPARTMENTS);
        for (WebElement element : lblDepartment) {
            String actualDepartment = webUI.getText(element);
            if (actualDepartment.equals(department)) {
                return true;
            }
        }
        return false;
    }

    public void clickEditButton(String email) {
        List<WebElement> lblEmails = webUI.findWebElements(USER_TABLE_LBL_EMAILS);
        List<WebElement> btnEdits = webUI.findWebElements(USER_TABLE_ICON_EDITS);
        for (int i = 0; i < lblEmails.size(); i++) {
            String actualEmail = webUI.getText(lblEmails.get(i));
            if (actualEmail.equals(email)) {
                btnEdits.get(i).click();
                break;
            }
        }
    }

    public void clickDeleteButton(String email) {
        List<WebElement> lblEmails = webUI.findWebElements(USER_TABLE_LBL_EMAILS);
        List<WebElement> btnDeletes = webUI.findWebElements(USER_TABLE_ICON_DELETES);
        for (int i = 0; i < lblEmails.size(); i++) {
            String actualEmail = webUI.getText(lblEmails.get(i));
            if (actualEmail.equals(email)) {
                btnDeletes.get(i).click();
                break;
            }
        }
    }


    private void editExistingUser(String email, String firstName, String lastName, String newEmail, String age, String salary, String department) {
        clickEditButton(email);
        inputFirstName(firstName);
        inputLastName(lastName);
        inputEmail(newEmail);
        inputAge(age);
        inputSalary(salary);
        inputDepartment(department);
        submitButtonSubmit();
    }

    @Test
    public void US001_Create_a_user_successfully() {
        addNewUser("Lily", "Nguyen", "lily@gmail.com", "23", "100", "IT");
        Assert.assertTrue(shouldShowFirstName("Lily"));
        Assert.assertTrue(shouldShowLastName("Nguyen"));
        Assert.assertTrue(shouldShowEmail("lily@gmail.com"));
        Assert.assertTrue(shouldShowAge("23"));
        Assert.assertTrue(shouldShowSalary("100"));
        Assert.assertTrue(shouldShowDepartment("IT"));
    }

    @Test
    public void US002_Edit_a_user_successfully() {
        editExistingUser("lily@gmail.com", "Huong", "Pham", "huong@gmail.com", "24", "2000", "PM");
        Assert.assertTrue(shouldShowFirstName("Huong"));
        Assert.assertTrue(shouldShowLastName("Pham"));
        Assert.assertTrue(shouldShowEmail("huong@gmail.com"));
        Assert.assertTrue(shouldShowAge("24"));
        Assert.assertTrue(shouldShowSalary("2000"));
        Assert.assertTrue(shouldShowDepartment("PM"));
    }

    @Test
    public void US003_Delete_a_user_successfully() {
        clickDeleteButton("huong@gmail.com");
        Assert.assertFalse(shouldShowFirstName("Huong"));
    }

    @AfterMethod
    public void tearDown() {
        logger.info("================================== Tear down =================================");
    }

    @AfterTest
    public void afterTest() {
        webUI.closeBrowser();
    }
}
