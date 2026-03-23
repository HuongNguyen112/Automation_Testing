package com.automation.exercise.pages;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.model.User;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Users extends BasePage {
//    private final String BTN_ADD = "//button[@id='addNewRecordButton']";
//    private final String REGISTRATION_FORM_POPUP_TXT_FIRST_NAME = "//form[@id='userForm']//input[@id='firstName']";
//    private final String REGISTRATION_FORM_POPUP_TXT_LAST_NAME = "//form[@id='userForm']//input[@id='lastName']";
//    private final String REGISTRATION_FORM_POPUP_TXT_EMAIL = "//form[@id='userForm']//input[@id='userEmail']";
//    private final String REGISTRATION_FORM_POPUP_TXT_AGE = "//form[@id='userForm']//input[@id='age']";
//    private final String REGISTRATION_FORM_POPUP_TXT_SALARY = "//form[@id='userForm']//input[@id='salary']";
//    private final String REGISTRATION_FORM_POPUP_TXT_DEPARTMENT = "//form[@id='userForm']//input[@id='department']";
//    private final String REGISTRATION_FORM_POPUP_BTN_SUBMIT = "//button[@id='submit']";
//    private final String USER_TABLE_LBL_FIRST_NAMES = "//div[@role='grid']//div[@role='gridcell'][1]";
//    private final String USER_TABLE_LBL_LAST_NAMES = "//div[@role='grid']//div[@role='gridcell'][2]";
//    private final String USER_TABLE_LBL_EMAILS = "//div[@role='grid']//div[@role='gridcell'][4]";
//    private final String USER_TABLE_LBL_AGES = "//div[@role='grid']//div[@role='gridcell'][3]";
//    private final String USER_TABLE_LBL_SALARIES = "//div[@role='grid']//div[@role='gridcell'][5]";
//    private final String USER_TABLE_LSL_DEPARTMENTS = "//div[@role='grid']//div[@role='gridcell'][6]";
//    private final String USER_TABLE_ICON_ACTIONS = "//div[@role='grid']//div[@role='gridcell'][7]";
//    private final String USER_TABLE_ICON_EDITS = "//div[@class='action-buttons']/span[starts-with(@id,'edit-record')]";
//    private final String USER_TABLE_ICON_DELETES = "//div[@class='action-buttons']/span[starts-with(@id,'delete-record')]";
//    private final String TXT_SEARCH_USER = "//input[@id='searchBox']";


    public Users(WebUI webUI) {
        super(webUI);
        setRepoFile(Users.class.getSimpleName());
    }

    @Step("Click Add button")
    public void clickAddButton() {
        webUI.takeScreenShortAndHighlight(findTestObject("BTN_ADD"));
        webUI.click(findTestObject("BTN_ADD"));
        webUI.takeScreenshot();
    }

    @Step("Input First Name {0}")
    public void inputFirstName(String firstName) {
        webUI.takeScreenShortAndHighlight(findTestObject("REGISTRATION_FORM_POPUP_TXT_FIRST_NAME"));
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_FIRST_NAME"), firstName);
        webUI.takeScreenshot();
    }

    @Step("Input Last Name {0} ")
    public void inputLastName(String lastName) {
        webUI.takeScreenShortAndHighlight(findTestObject("REGISTRATION_FORM_POPUP_TXT_LAST_NAME"));
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_LAST_NAME"), lastName);
        webUI.takeScreenshot();
    }

    @Step("Input Email {0}")
    public void inputEmail(String email) {
        webUI.takeScreenShortAndHighlight(findTestObject("REGISTRATION_FORM_POPUP_TXT_EMAIL"));
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_EMAIL"), email);
        webUI.takeScreenshot();
    }

    @Step("Input Age {0}")
    public void inputAge(String age) {
        webUI.takeScreenShortAndHighlight(findTestObject("REGISTRATION_FORM_POPUP_TXT_AGE"));
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_AGE"), age);
        webUI.takeScreenshot();
    }

    @Step("Input Salary {0}")
    public void inputSalary(String salary) {
        webUI.takeScreenShortAndHighlight(findTestObject("REGISTRATION_FORM_POPUP_TXT_SALARY"));
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_SALARY"), salary);
        webUI.takeScreenshot();
    }

    @Step("Input Department {0}")
    public void inputDepartment(String department) {
        webUI.takeScreenShortAndHighlight(findTestObject("REGISTRATION_FORM_POPUP_TXT_DEPARTMENT"));
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_DEPARTMENT"), department);
        webUI.takeScreenshot();
    }

    @Step("Click Submit button")
    public void submitButtonSubmit() {
        webUI.takeScreenShortAndHighlight(findTestObject("REGISTRATION_FORM_POPUP_BTN_SUBMIT"));
        webUI.click(findTestObject("REGISTRATION_FORM_POPUP_BTN_SUBMIT"));
        webUI.takeScreenshot();
    }

    @Step("Add new user: first name {0}, last name {1}, email {2}, age {3}, salary {4}, department{5}")
    public void addNewUser(String firstName, String lastName, String email, String age, String salary, String department) {
        clickAddButton();
        inputFirstName(firstName);
        inputLastName(lastName);
        inputEmail(email);
        inputAge(age);
        inputSalary(salary);
        inputDepartment(department);
        submitButtonSubmit();
    }

    @Step("Add new user: {0}")
    public void addNewUser(User user) {
        clickAddButton();
        inputFirstName(user.getFirstName());
        inputLastName(user.getLastName());
        inputEmail(user.getEmail());
        inputAge(user.getAge());
        inputSalary(user.getSalary());
        inputDepartment(user.getDepartment());
        submitButtonSubmit();
        webUI.delayInSeconds(3);
    }

    @Step("Should show first name {0} in the user table")
    public boolean shouldShowFirstName(String email, String expectedFirstName) {
//        List<WebElement> lblFirstName = webUI.findWebElements(findTestObject("USER_TABLE_LBL_FIRST_NAMES"));
//        for (WebElement element : lblFirstName) {
//            String actualFirstName = webUI.getText(element);
//            if (actualFirstName.equals(firstName)) {
//                webUI.takeScreenshot();
//                return true;
//            }
//        }
//        webUI.takeScreenshot();

        String actualFirstName = webUI.getText(webUI.findWebElement(String.format(findTestObject("USER_TABLE_LBL_FIRST_NAMES"), email)));
        webUI.takeScreenShortAndHighlight(actualFirstName);
        return expectedFirstName.equals(actualFirstName);
    }

    @Step("Should show last name {0} in the user table")
    public boolean shouldShowLastName(String email, String expectedLastName) {
//        List<WebElement> lblLastName = webUI.findWebElements(findTestObject("USER_TABLE_LBL_LAST_NAMES"));
//        for (WebElement element : lblLastName) {
//            String actualLastName = webUI.getText(element);
//            if (actualLastName.equals(lastName)) {
//                webUI.takeScreenshot();
//                return true;
//            }
//        }
//        webUI.takeScreenshot();
//        return false;

        String actualLastName = webUI.getText(webUI.findWebElement(String.format(findTestObject("USER_TABLE_LBL_LAST_NAMES"), email)));
        webUI.takeScreenShortAndHighlight(actualLastName);
        return expectedLastName.equals(actualLastName);
    }

    @Step("Should show email {0} in the user table")
    public boolean shouldShowEmail(String email) {
        List<WebElement> lblEmail = webUI.findWebElements("USER_TABLE_LBL_EMAILS");
        for (WebElement element : lblEmail) {
            String actualEmail = webUI.getText(element);
            if (actualEmail.equals(email)) {
                webUI.takeScreenshot();
                return true;
            }
        }
        webUI.takeScreenshot();
        return false;
    }

    @Step("Should show age {0} in the user table")
    public boolean shouldShowAge(String age) {
        List<WebElement> lblAge = webUI.findWebElements(findTestObject("USER_TABLE_LBL_AGES"));
        for (WebElement element : lblAge) {
            String actualAge = webUI.getText(element);
            if (actualAge.equals(age)) {
                webUI.takeScreenshot();
                return true;
            }
        }
        webUI.takeScreenshot();
        return false;
    }

    @Step("Should show salary {0} in the user table")
    public boolean shouldShowSalary(String salary) {
        List<WebElement> lblSalary = webUI.findWebElements("USER_TABLE_LBL_SALARIES");
        for (WebElement element : lblSalary) {
            String actualSalary = webUI.getText(element);
            if (actualSalary.equals(salary)) {
                webUI.takeScreenshot();
                return true;
            }
        }
        webUI.takeScreenshot();
        return false;
    }

    @Step("Should show department {0} in the user table")
    public boolean shouldShowDepartment(String department) {
        List<WebElement> lblDepartment = webUI.findWebElements(findTestObject("USER_TABLE_LSL_DEPARTMENTS"));
        for (WebElement element : lblDepartment) {
            String actualDepartment = webUI.getText(element);
            if (actualDepartment.equals(department)) {
                webUI.takeScreenshot();
                return true;
            }
        }
        webUI.takeScreenshot();
        return false;
    }

    @Step("Click edit user: {0}")
    public void clickEditButton(String email) {
//        List<WebElement> lblEmails = webUI.findWebElements(findTestObject("USER_TABLE_LBL_EMAILS"));
//        List<WebElement> btnEdits = webUI.findWebElements(findTestObject("USER_TABLE_ICON_EDITS"));
//        for (int i = 0; i < lblEmails.size(); i++) {
//            String actualEmail = webUI.getText(lblEmails.get(i));
//            if (actualEmail.equals(email)) {
//                WebElement editButton = btnEdits.get(i);
////                webUI.takeScreenshot();
////                editButton.click();
//                webUI.takeScreenShortAndHighlight(editButton);
//                webUI.enhancedClick(editButton);
//                webUI.takeScreenshot();
//                break;
//            }
//        }
        webUI.click(webUI.findWebElement(String.format(findTestObject("USER_TABLE_ICON_EDITS"), email)));
        webUI.takeScreenShortAndHighlight(webUI.findWebElement(String.format(findTestObject("USER_TABLE_ICON_EDITS"), email)));
    }

    @Step("Click edit user: {0}")
    public void clickEditButton02(String email) {
        List<WebElement> lblEmails = webUI.findWebElements(findTestObject("USER_TABLE_LBL_EMAILS"));
        List<WebElement> btnEdits = webUI.findWebElements(findTestObject("USER_TABLE_ICON_ACTIONS"));
        for (int i = 0; i < lblEmails.size(); i++) {
            String actualEmail = webUI.getText(lblEmails.get(i));
            if (actualEmail.equals(email)) {
                webUI.takeScreenShortAndHighlight(btnEdits.get(i));
                webUI.clickOffset(btnEdits.get(i), -25, 0);
                webUI.takeScreenshot();
                break;
            }
        }
    }

    @Step("Click delete user: {0}")
    public void clickDeleteButton(String email) {
//        List<WebElement> lblEmails = webUI.findWebElements(findTestObject("USER_TABLE_LBL_EMAILS"));
//        List<WebElement> btnDeletes = webUI.findWebElements(findTestObject("USER_TABLE_ICON_DELETES"));
//        for (int i = 0; i < lblEmails.size(); i++) {
//            String actualEmail = webUI.getText(lblEmails.get(i));
//            if (actualEmail.equals(email)) {
//                webUI.takeScreenShortAndHighlight(btnDeletes.get(i));
//                btnDeletes.get(i).click();
//                webUI.takeScreenshot();
//                break;
//            }
//        }
        webUI.click(webUI.findWebElement(String.format(findTestObject("USER_TABLE_ICON_DELETES"), email)));
        webUI.takeScreenShortAndHighlight(webUI.findWebElement(String.format(findTestObject("USER_TABLE_ICON_DELETES"), email)));
    }

    public boolean isUserDisplayed(String email){
        return webUI.verifyElementIsVisible(String.format(findTestObject("USER_TABLE_LBL_EMAILS"), email));
    }

    @Step("Click delete user: {0}")
    public void clickDeleteButton02(String email) {
        List<WebElement> lblEmails = webUI.findWebElements(findTestObject("USER_TABLE_LBL_EMAILS"));
        List<WebElement> btnDeletes = webUI.findWebElements(findTestObject("USER_TABLE_ICON_ACTIONS"));
        for (int i = 0; i < lblEmails.size(); i++) {
            String actualEmail = webUI.getText(lblEmails.get(i));
            if (actualEmail.equals(email)) {
                webUI.takeScreenShortAndHighlight(btnDeletes.get(i));
                webUI.clickOffset(btnDeletes.get(i), 25, 0);
                webUI.takeScreenshot();
                break;
            }
        }
    }

    @Step("Edit existing user who has email {0}: first name {0}, last name {1}, email {2}, age {3}, salary {4}, department{5}")
    public void editExistingUser(String email, String firstName, String lastName, String newEmail, String age, String salary, String department) {
        clickEditButton(email);
        inputFirstName(firstName);
        inputLastName(lastName);
        inputEmail(newEmail);
        inputAge(age);
        inputSalary(salary);
        inputDepartment(department);
        submitButtonSubmit();
    }

    @Step("Search user by email: {0}")
    public void searchExistingUser(String email) {
        webUI.takeScreenShortAndHighlight(findTestObject("TXT_SEARCH_USER"));
        webUI.type(findTestObject("TXT_SEARCH_USER"), Keys.chord(email, Keys.ENTER));
        webUI.takeScreenshot();
    }

}
//slot 9 1h33