package org.nvpilot.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.nvpilot.constants.BaseConstant;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;
public class WaitUtils {

    // Explicit wait method for visibility of element located by locator
    public static void waitForVisibility(WebDriver driver, By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Explicit wait for element to be clickable
    public static void waitForClickable(WebDriver driver, By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Explicit wait for element to be clickable
    public static void waitForPresenceOfAllElementsLocated(WebDriver driver, By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    // FluentWait for any custom condition
    public static <T> T fluentWait(WebDriver driver,
                                   Function<? super WebDriver, T> condition,
                                   int timeoutSeconds,
                                   int pollingMillis) {
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class);

        return wait.until(condition);
    }

    // Wait for page title and validate
    public static boolean waitForTitle(WebDriver driver, String title, int timeoutSeconds, int pollingMillis) {
        return fluentWait(driver, ExpectedConditions.titleIs(title), timeoutSeconds, pollingMillis);
    }


    //Wait for the element visibility
    public static boolean isElementVisible(WebDriver driver, By locator, int timeoutSeconds) {
        try {
            waitForVisibility(driver, locator, timeoutSeconds);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    //Wait for the element clickability
    public static boolean isElementClickable(WebDriver driver, By locator, int timeoutSeconds) {
        try {
            waitForClickable(driver, locator, timeoutSeconds);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public static void hardWait(WebDriver driver, int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));

        try {
            driver.findElements(org.openqa.selenium.By.id("non-existent-element"));
        } catch (Exception ignored) {
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
    }

    // Waits for element to be clickable with polling
    public static boolean waitUntilClickable(WebDriver driver,
                                             By locator,
                                             int timeoutSeconds,
                                             int pollingMillis) {
        try {
            fluentWait(driver,
                    ExpectedConditions.elementToBeClickable(locator),
                    timeoutSeconds,
                    pollingMillis);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void waitForPageToLoad(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(BaseConstant.EXTENDED_WAIT_TIMEOUT));
        // Wait for document.readyState
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
        wait.until(webDriver -> (Boolean) ((JavascriptExecutor) webDriver)
                .executeScript("return (typeof jQuery === 'undefined') || (jQuery.active === 0);"));
    }


}
