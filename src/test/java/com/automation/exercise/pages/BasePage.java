package com.automation.exercise.pages;

import com.automation.exercise.common.helper.FileHelper;
import com.automation.exercise.common.keyword.WebUI;
import com.google.gson.JsonParser;
import com.jayway.jsonpath.JsonPath;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Paths;

public class BasePage {
    protected WebUI webUI;
    private final Logger LOGGER = LoggerFactory.getLogger(BasePage.class);

    public BasePage(WebUI webUI) {
        this.webUI = webUI;
    }

    private String repoFile;

    //private final String UI_FOLDER_PATH =System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "java" + File.separator + "com" + File.separator + "automation" + File.separator + "exercise" + File.separator + "ui" ;
    //src/test/java/com/automation/exercise/ui

    private final String UI_FOLDER_PATH =
            Paths.get(System.getProperty("user.dir"),
                            "src", "test",
                            "resources", "ui")
                    .toString();


    private String getRepoFile() {
//        String repoFilePath = UI_FOLDER_PATH + repoFile + ".json";
//        setRepoFile(Users.class.getSimpleName());
//        return repoFile;
        String pageName = this.getClass().getSimpleName();
        return Paths.get(UI_FOLDER_PATH, pageName + ".json").toString();
    }

    public void setRepoFile(String repoFile) {
        this.repoFile = repoFile;
    }

    public String findTestObject(String objectName) {
//        File repoFile = new File(getRepoFile());
//        try {
//            return JsonPath.parse(repoFile).read("$." + objectName);
//        } catch (Exception e) {
//            LOGGER.error("Failed to find test object '{}' in json file. Root cause: '{}'" + objectName, e.getMessage());
//        }
        return FileHelper.getValueFromJsonFile(getRepoFile(), objectName);
    }
}
