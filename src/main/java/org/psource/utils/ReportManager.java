package org.psource.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import lombok.Getter;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReportManager {

    private static ExtentReports extent;
    @Getter
    private static String reportPath;

    public static ExtentReports createInstance() {
        if (extent == null) {
            String timestamp = new SimpleDateFormat("ddMMyy_HHmmss").format(new Date());
            String reportDir = System.getProperty("user.dir") + "/output/test-report";
            new File(reportDir).mkdirs();

            reportPath = reportDir + "/pSourceReport_" + timestamp + ".html";

            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(reportPath);
            htmlReporter.config().setDocumentTitle("PlanSource Automation Report");
            htmlReporter.config().setReportName("PlanSource UI Test Results");
            htmlReporter.config().setReportName("PlanSource Test Report");
            htmlReporter.config().setDocumentTitle("Automation Report");
            htmlReporter.config().setTheme(Theme.STANDARD);
            htmlReporter.config().setTimelineEnabled(true);

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome");

            System.setProperty("dynamic.report.name", reportPath);
        }
        return extent;
    }

}
