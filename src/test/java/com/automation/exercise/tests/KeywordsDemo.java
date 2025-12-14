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
    @Test(enabled = false)
    public void testKeywords01() {
        WebUI webUI = new WebUI();
        webUI.openBrowser("chrome", "https://dantri.com.vn/");
        String actualTitle = webUI.getTitle();
        String expectedTitle = "";
        Assert.assertEquals(actualTitle, expectedTitle);
        Assert.assertTrue(webUI.verifyTitle("Tin tức Việt Nam và quốc tế nóng, nhanh, cập nhật 24h | Báo Dân trí"));
        webUI.closeBrowser();
    }
    @Test
    public void testKeywords02() {
        WebUI webUI = new WebUI();
        webUI.openBrowser("chrome");
        webUI.navigateToUrl("https://dantri.com.vn/");
        webUI.maximizeWindow();
        webUI.refresh();
        webUI.navigateToUrl("https://vnexpress.net");
        webUI.back();
        webUI.forward();
        webUI.closeBrowser();
    }

}
