package org.psource.testhelper;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class AssertLogger {

    public static void assertTrue(Logger logger, boolean condition, String message) {
        try {
            Assert.assertTrue(condition, message);
            logger.info("✅ PASS : Test Step");
        } catch (AssertionError e) {
            logger.error("❌ FAIL: {}", message);
            throw e;
        }
    }

    public static void assertEquals(Logger logger, Object actual, Object expected, String message) {
        try {
            Assert.assertEquals(actual, expected, message);
            logger.info("✅ PASS : Test Step");
        } catch (AssertionError e) {
            logger.error("❌ FAIL: {} :: Expected: {}, Actual: {}", message, expected, actual);
            throw e;
        }
    }
}
