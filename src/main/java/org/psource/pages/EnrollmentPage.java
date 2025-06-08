package org.psource.pages;

import lombok.Getter;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.psource.constants.BaseConstant;
import org.psource.utils.LoggerClass;
import org.psource.utils.WaitUtils;

@Getter
public class EnrollmentPage {

    private final WebDriver driver;
    private static final Logger logger = LoggerClass.getLogger(EnrollmentPage.class);
    @Getter
    private final By newHireEnrollmentLink     = By.xpath(".//*[@id='summary-anchor']/strong/a[@href='/admin/subscriber/use_as_subscriber_initial']");
    @Getter
    private final By getStartedButton          = By.id("enrollmentStepOne");
    private final By addedFamilyMemberDetails  = By.xpath(".//*[contains(@class,'family-active-match') and contains(@class,'has-actions-two-row')]/div/h4");
    public EnrollmentPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickNewHireEnrollmentLink()
    {
        logger.info("Clicking new Hire enrollment details");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, newHireEnrollmentLink, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(newHireEnrollmentLink).click();
        WaitUtils.waitForPageToLoad(driver);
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
