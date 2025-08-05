package org.nvpilot.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggerClass {

    public static String setupLoggerWithTimestamp() {
        try {
            String timestamp = new SimpleDateFormat("ddMMyy_HHmmss").format(new Date());

            File logDir = new File("output/logs");

            if (!logDir.exists()) {
                boolean dirCreated = logDir.mkdirs();
                if (!dirCreated) {
                    System.err.println("Failed to create log directory: " + logDir.getAbsolutePath());
                }
            }
            File logFile = new File(logDir, "assignmentSmoke_" + timestamp + ".log");
            if (!logFile.exists()) {
                boolean fileCreated = logFile.createNewFile();
                if (!fileCreated) {
                    System.err.println("Failed to create log file: " + logFile.getAbsolutePath());
                }
            }
            System.setProperty("dynamic.log.name", logFile.getAbsolutePath());
            System.out.println("Log file will be: " + logFile.getAbsolutePath());
            return logFile.getAbsolutePath();

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to setup logging file", e);
        }
    }

    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }
}
