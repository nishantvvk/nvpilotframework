package org.nvpilot.utils;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.nvpilot.pages.ProductDetailsPage;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class TestBaseHelper{

    private final WebDriver driver;
    private static final Logger logger = LoggerClass.getLogger(ProductDetailsPage.class);
    Random random;
    public TestBaseHelper(WebDriver driver) {
        this.driver = driver;
    }

    // Take a screenshot
    public void takeScreenshot(String filename) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File("screenshots/" + filename + ".png");
            logger.debug("takeScreenshot and store as " + filename);
            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        logger.debug("scrollToElement " + locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void jsClick(By locator) {
        WebElement element = driver.findElement(locator);
        logger.debug("jsClick " + locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void refreshPage() {
        driver.navigate().refresh();
        logger.debug("Refreshed Page!!");
        WaitUtils.waitForPageToLoad(driver);
    }

    public boolean isElementPresent(By locator) {
        logger.debug("isElementPresent " + locator);
        return (driver.findElement(locator).isDisplayed() && driver.findElement(locator).isEnabled());
    }

    public String appendRandomString(String original, int size) {
        random = new Random();
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder randomStr = new StringBuilder(size);

        for (int i = 0; i < size; i++) {
            int index = random.nextInt(characters.length());
            randomStr.append(characters.charAt(index));
        }

        return original + randomStr;
    }

    public String appendRandomNumber(String original, int size) {
        random = new Random();
        String characters = "0123456789";

        StringBuilder randomStr = new StringBuilder(size);

        for (int i = 0; i < size; i++) {
            int index = random.nextInt(characters.length());
            randomStr.append(characters.charAt(index));
        }

        return original + randomStr;
    }


    public long generateSSNRandomText()
    {
        random = new Random();
        int area  = random.nextInt(900) + 100;
        int group = random.nextInt(90) + 10;
        int serial= random.nextInt(9000) + 1000;
        String ssnString = String.format("%03d%02d%04d", area, group, serial);
        return Long.parseLong(ssnString);
    }

    public String generateRandomNumber(int size)
    {
        random = new Random();
        String characters = "0123456789";
        StringBuilder randomNumber = new StringBuilder(size);

        for (int i = 0; i < size; i++) {
            int index = random.nextInt(characters.length());
            randomNumber.append(characters.charAt(index));
        }
        return randomNumber.toString();
    }

    public String getDateTwoDaysAgoAsPlainString() {
        LocalDate twoDaysAgo = LocalDate.now().minusDays(2);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMddyyyy");
        return twoDaysAgo.format(formatter);
    }

}
