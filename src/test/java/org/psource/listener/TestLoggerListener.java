package org.psource.listener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestLoggerListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(TestLoggerListener.class);

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.info("✅ PASS: Test '" + testName + "' completed successfully.");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable error = result.getThrowable();
        logger.error("\u001B[31m❌ FAIL: Test '" + testName + "' failed.\nReason: " + error.getMessage() + "\u001B[0m");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.warn("⚠️ SKIPPED: Test '" + testName + "' was skipped.");
    }

    @Override
    public void onStart(ITestContext context) {
        logger.info("📋 Starting test suite: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("🧾 Finished test suite: " + context.getName());
    }
}
