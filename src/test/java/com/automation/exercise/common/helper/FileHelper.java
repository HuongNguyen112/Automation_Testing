package com.automation.exercise.common.helper;

import com.jayway.jsonpath.JsonPath;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;

public class FileHelper {
    private static Logger LOGGER = LoggerFactory.getLogger(FileHelper.class.getName());

    public static String getFileExtension(String fileName) {
        if (fileName == null || fileName.lastIndexOf(".") == -1) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }

    public static void deleteFolder(String folderPath) {
        try {
            LOGGER.info("Deleting folder: " + folderPath);
            File folder = new File(folderPath);
            if (!folder.exists()) {
                return;
            }
            if (folder.isDirectory()) {
                File[] files = folder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        deleteFolder(file.getPath());
                    }
                } else {
                    folder.delete();
                }
                LOGGER.info("Folder successfully deleted");
            }
        } catch (Exception e) {
            LOGGER.error("Failed to delete folder: " + folderPath, e.getMessage());
        }
    }

    public static String getValueFromJsonFile(String filePath, String key) {
        File repoFile = new File(filePath);
        try {
            return JsonPath.parse(repoFile).read("$." + key);
        } catch (Exception e) {
            LOGGER.error("Failed to find test object '{}' in the json file. Root cause: {}", key, e.getMessage());
        }
        return null;
    }
}
