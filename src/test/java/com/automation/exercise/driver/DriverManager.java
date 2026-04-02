package com.automation.exercise.driver;


public class DriverManager {
    public static ThreadLocal<String> browser = new ThreadLocal<>();
    public static ThreadLocal<String> url = new ThreadLocal<>();

    public static void setBrowser(String b) {
        browser.set(b);
    }

    public static String getBrowser() {
        return browser.get();
    }

    public static void setUrl(String u) {
        url.set(u);
    }

    public static String getUrl() {
        return url.get();
    }
}


