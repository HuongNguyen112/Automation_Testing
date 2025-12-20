package com.automation.exercise.tests;

import com.automation.exercise.common.keyword.WebUI;
import org.testng.Assert;
import org.testng.annotations.Test;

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
    @Test(enabled = false)
    public void testKeywords01() {
        webUI.openBrowser("chrome", "https://dantri.com.vn/");
        String actualTitle = webUI.getTitle();
        String expectedTitle = "";
        Assert.assertEquals(actualTitle, expectedTitle);
        Assert.assertTrue(webUI.verifyTitle("Tin tức Việt Nam và quốc tế nóng, nhanh, cập nhật 24h | Báo Dân trí"));
        webUI.closeBrowser();
    }
    @Test(enabled = false)
    public void testKeywords02() {
        webUI.openBrowser("chrome");
        webUI.navigateToUrl("https://dantri.com.vn/");
        webUI.maximizeWindow();
        webUI.refresh();
        webUI.navigateToUrl("https://vnexpress.net");
        webUI.back();
        webUI.forward();
        webUI.closeBrowser();
    }
    @Test
    public void testKeywords03() {
        webUI.openBrowser("chrome","https://demoqa.com/text-box");
        //webUI.maximizeWindow();
        String txtFullname = "id:userName";//"//input[@id='userName']"
        webUI.type(txtFullname,"Lily");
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
        webUI.closeBrowser();
    }


}
