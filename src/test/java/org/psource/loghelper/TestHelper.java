package org.psource.loghelper;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Cookie;
import org.psource.utils.LoggerClass;

import java.io.File;

public class TestHelper {
    private static final Logger logger = LoggerClass.getLogger(TestHelper.class);

    public String getSessionIDFromCookie(Cookie sessionCookie)
    {
        String sessionId = "";
        if (sessionCookie != null) {
            sessionId = sessionCookie.getValue();
            logger.info("Session ID: {}", sessionId);
        } else {
            logger.info("Session cookie not found");
        }
        return sessionId;
    }

    public boolean isFileDownloaded(String downloadDir, String fileName) {
        File dir = new File(downloadDir);
        File[] dirContents = dir.listFiles();

        if (dirContents != null) {
            for (File file : dirContents) {
                if (file.getName().equals(fileName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void cleanDirectory(String dirPath) {
        File dir = new File(dirPath);
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                file.delete();
            }
        }
    }
}
