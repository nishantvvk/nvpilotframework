package org.nvpilot.pages;

import lombok.Getter;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.nvpilot.constants.BaseConstant;
import org.nvpilot.utils.LoggerClass;
import org.nvpilot.utils.WaitUtils;

@Getter
public class CartPage {

    private final WebDriver driver;
    private static final Logger logger = LoggerClass.getLogger(CartPage.class);
    private final By getStartedButton          = By.id("enrollmentStepOne");
    private final By addedFamilyMemberDetails  = By.xpath(".//*[contains(@class,'family-active-match') and contains(@class,'has-actions-two-row')]/div/h4");
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }


    public void clickGetStartedButton()
    {
        logger.info("Clicking new get started button");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, getStartedButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(getStartedButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public String addedFamilyMemberDetailsGetText()
    {
       logger.info("Get text from the heading of the added family member details");
       return driver.findElement(addedFamilyMemberDetails).getText();
    }
}
