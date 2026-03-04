package com.automation.exercise.pages;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.ui.UserUI;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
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

    public void clickAddButton() {
        webUI.click(findTestObject("BTN_ADD"));
    }

    public void inputFirstName(String firstName) {
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_FIRST_NAME"), firstName);
    }

    public void inputLastName(String lastName) {
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_LAST_NAME"), lastName);
    }

    public void inputEmail(String email) {
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_EMAIL"), email);
    }

    public void inputAge(String age) {
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_AGE"), age);
    }

    public void inputSalary(String salary) {
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_SALARY"), salary);
    }

    public void inputDepartment(String department) {
        webUI.type(findTestObject("REGISTRATION_FORM_POPUP_TXT_DEPARTMENT"), department);
    }

    public void submitButtonSubmit() {
        webUI.click(findTestObject("REGISTRATION_FORM_POPUP_BTN_SUBMIT"));
    }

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

    public boolean shouldShowFirstName(String firstName) {
        List<WebElement> lblFirstName = webUI.findWebElements(findTestObject("USER_TABLE_LBL_FIRST_NAMES"));
        for (WebElement element : lblFirstName) {
            String actualFirstName = webUI.getText(element);
            if (actualFirstName.equals(firstName)) {
                return true;
            }
        }
        return false;
    }

    public boolean shouldShowLastName(String lastName) {
        List<WebElement> lblLastName = webUI.findWebElements(findTestObject("USER_TABLE_LBL_LAST_NAMES"));
        for (WebElement element : lblLastName) {
            String actualLastName = webUI.getText(element);
            if (actualLastName.equals(lastName)) {
                return true;
            }
        }
        return false;
    }

    public boolean shouldShowEmail(String email) {
        List<WebElement> lblEmail = webUI.findWebElements("USER_TABLE_LBL_EMAILS");
        for (WebElement element : lblEmail) {
            String actualEmail = webUI.getText(element);
            if (actualEmail.equals(email)) {
                return true;
            }
        }
        return false;
    }

    public boolean shouldShowAge(String age) {
        List<WebElement> lblAge = webUI.findWebElements(findTestObject("USER_TABLE_LBL_AGES"));
        for (WebElement element : lblAge) {
            String actualAge = webUI.getText(element);
            if (actualAge.equals(age)) {
                return true;
            }
        }
        return false;
    }

    public boolean shouldShowSalary(String salary) {
        List<WebElement> lblSalary = webUI.findWebElements("USER_TABLE_LBL_SALARIES");
        for (WebElement element : lblSalary) {
            String actualSalary = webUI.getText(element);
            if (actualSalary.equals(salary)) {
                return true;
            }
        }
        return false;
    }

    public boolean shouldShowDepartment(String department) {
        List<WebElement> lblDepartment = webUI.findWebElements(findTestObject("USER_TABLE_LSL_DEPARTMENTS"));
        for (WebElement element : lblDepartment) {
            String actualDepartment = webUI.getText(element);
            if (actualDepartment.equals(department)) {
                return true;
            }
        }
        return false;
    }

    public void clickEditButton(String email) {
        List<WebElement> lblEmails = webUI.findWebElements(findTestObject("USER_TABLE_LBL_EMAILS"));
        List<WebElement> btnEdits = webUI.findWebElements(findTestObject("USER_TABLE_ICON_EDITS"));
        for (int i = 0; i < lblEmails.size(); i++) {
            String actualEmail = webUI.getText(lblEmails.get(i));
            if (actualEmail.equals(email)) {
                WebElement editButton = btnEdits.get(i);
                webUI.enhancedClick(editButton);
                break;
            }
        }
    }

    public void clickEditButton02(String email) {
        List<WebElement> lblEmails = webUI.findWebElements(findTestObject("USER_TABLE_LBL_EMAILS"));
        List<WebElement> btnEdits = webUI.findWebElements(findTestObject("USER_TABLE_ICON_ACTIONS"));
        for (int i = 0; i < lblEmails.size(); i++) {
            String actualEmail = webUI.getText(lblEmails.get(i));
            if (actualEmail.equals(email)) {
                webUI.clickOffset(btnEdits.get(i), -25, 0);
                break;
            }
        }
    }

    public void clickDeleteButton(String email) {
        List<WebElement> lblEmails = webUI.findWebElements(findTestObject("USER_TABLE_LBL_EMAILS"));
        List<WebElement> btnDeletes = webUI.findWebElements(findTestObject("USER_TABLE_ICON_DELETES"));
        for (int i = 0; i < lblEmails.size(); i++) {
            String actualEmail = webUI.getText(lblEmails.get(i));
            if (actualEmail.equals(email)) {
                btnDeletes.get(i).click();
                break;
            }
        }
    }

    public void clickDeleteButton02(String email) {
        List<WebElement> lblEmails = webUI.findWebElements(findTestObject("USER_TABLE_LBL_EMAILS"));
        List<WebElement> btnDeletes = webUI.findWebElements(findTestObject("USER_TABLE_ICON_ACTIONS"));
        for (int i = 0; i < lblEmails.size(); i++) {
            String actualEmail = webUI.getText(lblEmails.get(i));
            if (actualEmail.equals(email)) {
                webUI.clickOffset(btnDeletes.get(i), 25, 0);
                break;
            }
        }
    }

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

    public void searchExistingUser(String email) {
        webUI.type(findTestObject("TXT_SEARCH_USER"), Keys.chord(email, Keys.ENTER));
    }

}
