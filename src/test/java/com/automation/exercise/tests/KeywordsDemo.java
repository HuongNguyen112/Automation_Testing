package com.automation.exercise.tests;

import com.automation.exercise.common.keyword.WebUI;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class KeywordsDemo {
//    public static void main(String[] args) throws InterruptedException {
//        WebUI webUI = new WebUI();
//        webUI.openBrowser("chrome", "https://dantri.com.vn/");
//        webUI.getTitle();
//        Thread.sleep(10000);
//        webUI.closeBrowser();
//
//    }

    private final String GURU_BANK_DEMO_URL = "http://demo.guru99.com/V4/index.php";

    private WebUI webUI;

    public KeywordsDemo() {
        webUI = new WebUI();
    }

    @BeforeMethod
    public void setup() {
        webUI.openBrowser("chrome");
    }

    @Test(enabled = false)
    public void testKeywords01() {
        webUI.navigateToUrl("https://dantri.com.vn/");
        String actualTitle = webUI.getTitle();
        String expectedTitle = "";
        Assert.assertEquals(actualTitle, expectedTitle);
        Assert.assertTrue(webUI.verifyTitle("Tin tức Việt Nam và quốc tế nóng, nhanh, cập nhật 24h | Báo Dân trí"));
        //webUI.closeBrowser();
    }

    @Test(enabled = false)
    public void testKeywords02() {
        //webUI.openBrowser("chrome");
        webUI.navigateToUrl("https://dantri.com.vn/");
        webUI.maximizeWindow();
        webUI.refresh();
        webUI.navigateToUrl("https://vnexpress.net");
        webUI.back();
        webUI.forward();
        // webUI.closeBrowser();
    }

    @Test(enabled = false)
    public void testKeywords03() {
        webUI.navigateToUrl("https://demoqa.com/text-box");
        //webUI.maximizeWindow();
        String txtFullname = "id:userName";//"//input[@id='userName']"
        webUI.type(txtFullname, "Lily");
        //webUI.delayInSeconds(5);
        String txtEmail = "id:userEmail"; //"//input[@id='userEmail']";
        webUI.type(txtEmail, "Lily@gmail.com");
        //webUI.delayInSeconds(5);
        String txtCurrentAddress = "//textarea[@id='currentAddress']";
        webUI.type(txtCurrentAddress, "Ha Noi");
        //webUI.delayInSeconds(5);
        String txtPermanentAddress = "//textarea[@id='permanentAddress']";
        webUI.type(txtPermanentAddress, "Ha Noi");
        //webUI.delayInSeconds(5);
        String btnSubmit = "//button[@id='submit']";
        webUI.click(btnSubmit);
        webUI.delayInSeconds(5);
        String lblFullname = "//p[@id='name']";
        String actualName = webUI.getText(lblFullname);
        Assert.assertEquals(actualName, ("Name:" + "Lily"));
        //webUI.closeBrowser();
    }

    @Test(enabled = false)
    public void testKeywords04() {
        goToCheckBoxDemo();
        String lbnImpressive = "//label[@for='impressiveRadio']";
        String rdoImpressive = "//input[@id='impressiveRadio']";
        webUI.maximizeWindow();
        Assert.assertTrue(webUI.verifyElementIsNotVisible(rdoImpressive));
        webUI.click(lbnImpressive);
        webUI.delayInSeconds(3);
    }

    @Test(enabled = false)
    public void testKeywords05() {
        webUI.navigateToUrl("https://demoqa.com/select-menu");
        webUI.maximizeWindow();
        String ddlColors = "id:oldSelectMenu";
        webUI.selectOptionByIndex(1, ddlColors);
        webUI.delayInSeconds(5);
        webUI.selectOptionByValue("2", ddlColors);
        webUI.delayInSeconds(5);
        webUI.selectOptionByLabel("Voilet", ddlColors);
        webUI.delayInSeconds(5);
    }

    @Test(enabled = false)
    public void testKeywords06() {
        webUI.navigateToUrl("https://demoqa.com/select-menu");
        webUI.maximizeWindow();
        clickGroupTextBox();
        webUI.delayInSeconds(5);
        selectGroup("Group 1, option 2");
        Assert.assertTrue(shouldShowSelectedGroupNameInGroupTextBox("Group 1, option 2"));
    }

    public void clickGroupTextBox(){
        String txtGroups = "//div[@id='withOptGroup']";
        webUI.click(txtGroups);
    }
    public void selectGroup(String groupName) {
        String ddlGroups = "//div[starts-with(@id,'react-select-') and contains(@id,'option')]";
        //webUI.click(ddlGroups);
        webUI.delayInSeconds(5);
        List<WebElement> ddlGroupOptions = webUI.findWebElements(ddlGroups);
        for(WebElement option : ddlGroupOptions) {
            String actualOptionText = webUI.getText(option);
            if(actualOptionText.equals(groupName)) {
                webUI.click(option);
                break;
            }
        }
    }

    public boolean shouldShowSelectedGroupNameInGroupTextBox(String groupName) {
        String ddlGroups = "//div[contains(@class,'singleValue')]";
        return webUI.verifyElementText(ddlGroups, groupName);
    }
    public void goToCheckBoxDemo() {
        webUI.navigateToUrl("https://demoqa.com/radio-button");
        webUI.maximizeWindow();
    }

    @Test(enabled = false)
    public void testKeywords07() {
        webUI.navigateToUrl("https://demoqa.com/browser-windows");
        webUI.maximizeWindow();
        String bntNewTab = "//button[@id='tabButton']";
        String lblHeader = "//h1[@id='sampleHeading']";
        String bntNewWindow = "//button[@id='windowButton']";
        String bntNewWindowMessage = "//button[@id='messageWindowButton']";
        webUI.click(bntNewTab);
       webUI.delayInSeconds(5);
        webUI.switchToWindowByIndex(1);
        //webUI.getText(lblHeader);
        Assert.assertTrue(webUI.verifyElementText(lblHeader,"This is a sample page"));
        webUI.closeWindowByIndex(1);
        webUI.delayInSeconds(5);
        webUI.switchToWindowByIndex(0);
        webUI.click(bntNewWindow);
        webUI.switchToWindowByUrl("https://demoqa.com/sample");
        Assert.assertTrue(webUI.verifyElementText(lblHeader,"This is a sample page"));
        webUI.closeWindowByUrl("https://demoqa.com/sample");
        webUI.delayInSeconds(5);
    }

    @Test(enabled = false)
    public void testKeywords08() {
        webUI.navigateToUrl("https://demoqa.com/text-box");
        webUI.maximizeWindow();
        String txtFulname = "//input[@id='userName']";
        String txtEmail = "//input[@id='userEmail']";
        webUI.type(txtFulname, "Lily Nguyen");
        webUI.press_CTRL_A(txtFulname);
        webUI.delayInSeconds(5);
        webUI.copy(txtFulname);
        webUI.paste(txtEmail);
        webUI.delayInSeconds(5);
        webUI.navigateToUrl("https://demoqa.com/tool-tips");
        webUI.mouseOver("//button[@id='toolTipButton']");
        webUI.delayInSeconds(5);
    }

    @Test(enabled = false)
    public void testKeywords09() {
        webUI.navigateToUrl("https://demoqa.com/text-box");
        webUI.maximizeWindow();
        String txtFullname = "id:userName";//"//input[@id='userName']"
        webUI.type(txtFullname, "Lily");
        //webUI.delayInSeconds(5);
        String txtEmail = "id:userEmail"; //"//input[@id='userEmail']";
        webUI.type(txtEmail, "Lily@gmail.com");
        //webUI.delayInSeconds(5);
        String txtCurrentAddress = "//textarea[@id='currentAddress']";
        webUI.type(txtCurrentAddress, "Ha Noi");
        //webUI.delayInSeconds(5);
        String txtPermanentAddress = "//textarea[@id='permanentAddress']";
        webUI.type(txtPermanentAddress, "Ha Noi");
        //webUI.delayInSeconds(5);
        String btnSubmit = "//button[@id='submit']";
        webUI.enhancedClick(btnSubmit);
        webUI.delayInSeconds(5);
        String lblFullname = "//p[@id='name']";
        String actualName = webUI.getText(lblFullname);
        Assert.assertEquals(actualName, ("Name:" + "Lily"));
    }

    @Test
    public void testKeywords10() {
        webUI.navigateToUrl("https://www.browserstack.com/guide/selenium-scroll-tutorial");
        webUI.maximizeWindow();
        String btnRunSelenium = "//a[text()='Run Selenium Tests on Real Devices']";
        webUI.scrollToElementAtCenterOfPage(btnRunSelenium);
        webUI.delayInSeconds(5);
        webUI.enhancedClick(btnRunSelenium);
    }




    @AfterMethod
    public void tearDown() {
        webUI.closeBrowser();
    }

}
