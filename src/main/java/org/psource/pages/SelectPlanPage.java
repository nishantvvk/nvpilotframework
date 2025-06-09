package org.psource.pages;

import lombok.Getter;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.psource.constants.BaseConstant;
import org.psource.utils.LoggerClass;
import org.psource.utils.TestBaseHelper;
import org.psource.utils.WaitUtils;

@Getter
public class SelectPlanPage {
    private final WebDriver driver;
    private final TestBaseHelper testBaseHelper;
    private static final Logger logger = LoggerClass.getLogger(SelectPlanPage.class);

    private final By shopForBenefitsButton           = By.xpath(".//*[@id = 'submit_form']/span[contains(text(),'Next: Shop for Benefits')]");
    private final By medicalBenefitShopPlanButton    = By.xpath(".//*[@id='Medical']/parent::div/following-sibling::section//a");
    private final By voluntaryEmployeeShopPlanButton = By.xpath(".//*[@aria-labelledby='VoluntaryEmployeeLife']//a");
    private final By selectMedicalPlanHeading        = By.id("skipNav");
    private final By updateCartPlanButton            = By.id("updateCartBtn");
    private final By healthPlanQuestionPrompt        = By.id("questionText");
    private final By healthPlanAnswerYes             = By.xpath(".//*[@class='radio']/input[@aria-label = 'Yes']/following-sibling::span");
    private final By healthPlanAnswerNo              = By.xpath(".//*[@class='radio']/input[@aria-label = 'No']/following-sibling::span");
    private final By nextPageButton                  = By.id("next");
    private final By savePlanButton                  = By.id("submit_form");
    private final By toBenefitsPageButton            = By.xpath(".//*[contains(@class,'btn-link back-nav')]");
    private final By voluntaryPlanPageTitle          = By.xpath(".//*[contains(@class,'page-header')]/h1[contains(text(),'Voluntary Employee Life:')]");
    private final By voluntaryPlanAmountDropdown     = By.id("volumeSelect");
    private final By voluntaryPlanConfirmationPopup  = By.id("plan_popup");
    private final By voluntaryPlanPopupConfirmButton = By.xpath(".//*[@id = 'plan_popup']//button[@type='submit']");
    private final By toggleNavigationButton          = By.id("toggleNavMenu");
    private final By adminToggleButton               = By.xpath(".//*[@data-submenu-key = 'admin' and @role='button']");
    private final By adminProceedToCheckoutButton    = By.xpath(".//*[@data-submenu-key = 'admin' and @role='button']/following-sibling::ul//span[contains(text(),'Proceed to Checkout')]");
    private final By checkoutBenefitButton           = By.xpath("//*[@id=\"app\"]//button[@type = 'submit']/span[contains(text(),'Checkout')]");
    private final By checkedOutConfirmationMessage   = By.xpath(".//*[@id='abovePageContent']/div[@class = 'feature-message']//p[@class = 'p-y-xs']");
    private final By downloadBenefitReportButton     = By.xpath(".//*[contains(@class,'fa-download')]/parent::button");

    public SelectPlanPage(WebDriver driver) {
        this.driver = driver;
        testBaseHelper = new TestBaseHelper(driver);
    }

    public void clickShopForBenefitsButton()
    {
        logger.info("Clicking on shop for benefits button");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, shopForBenefitsButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(shopForBenefitsButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickMedicalBenefitShopPlanButton()
    {
        logger.info("Clicking on add medical shop for benefits button");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, medicalBenefitShopPlanButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(medicalBenefitShopPlanButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickVoluntaryEmployeeShopPlanButton()
    {
        logger.info("Clicking on add voluntary employee shop for benefits button");
        WaitUtils.waitUntilClickable(driver, voluntaryEmployeeShopPlanButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        testBaseHelper.scrollToElement(voluntaryEmployeeShopPlanButton);
        try {
            driver.findElement(voluntaryEmployeeShopPlanButton).click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(voluntaryEmployeeShopPlanButton));
        }
        WaitUtils.waitForPageToLoad(driver);
    }

    public String getSelectMedicalPlanHeadingText() {
        logger.info("Getting text from select medical plan heading");
        return driver.findElement(selectMedicalPlanHeading).getText();
    }

    public void clickUpdateCartPlanButton()
    {
        logger.info("Clicking on update card button for adding benefits");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, updateCartPlanButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(updateCartPlanButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public String getHealthPlanQuestionPromptText() {
        logger.info("Getting text from health plan question");
        return driver.findElement(healthPlanQuestionPrompt).getText();
    }

    public void selectHealthPlanYesRadio()
    {
        logger.info("Select radio Yes for contribution to health plan");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, healthPlanAnswerYes, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(healthPlanAnswerYes).click();
    }

    public void selectHealthPlanNoRadio()
    {
        logger.info("Select radio No for contribution to health plan");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, healthPlanAnswerNo, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(healthPlanAnswerNo).click();
    }

    public void clickNextPageButton()
    {
        logger.info("Clicking on next button after selecting health plan");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, nextPageButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(nextPageButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickSavePlanButton()
    {
        logger.info("Clicking on save to submit form after selecting health plan");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, savePlanButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(savePlanButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickToBenefitsPageButton() {
        logger.info("Click and navigate to all benefits page");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, toBenefitsPageButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(toBenefitsPageButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public String getVoluntaryPlanPageTitleText() {
        logger.info("Getting text from voluntary plan title");
        return driver.findElement(voluntaryPlanPageTitle).getText();
    }

    public void selectVoluntaryPlanAmountDropdownByValue(String amount) {
        logger.info("selecting Employee gender {} ", amount);
        driver.findElement(voluntaryPlanAmountDropdown).click();
        new Select(driver.findElement(voluntaryPlanAmountDropdown)).selectByValue(amount);
    }

    public void clickVoluntaryPlanPopupConfirmButton() {
        logger.info("Click confirm the pop up for voluntary plan");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, voluntaryPlanPopupConfirmButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(voluntaryPlanPopupConfirmButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickToggleNavigationButton()
    {
        logger.info("Click toggle navigation button");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, toggleNavigationButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(toggleNavigationButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickAdminToggleButton()
    {
        logger.info("Click admin toggle button");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, adminToggleButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(adminToggleButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickAdminProceedToCheckoutButton()
    {
        logger.info("Click proceed to checkout button");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, adminProceedToCheckoutButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(adminProceedToCheckoutButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickCheckoutBenefitButton()
    {
        logger.info("Click on Checkout benefits button");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, checkoutBenefitButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(checkoutBenefitButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public String getCheckedOutConfirmationMessageText()
    {
        logger.info("Getting text from final confirmation message after checkout");
        return driver.findElement(checkedOutConfirmationMessage).getText();
    }

    public void clickDownloadBenefitReportButton()
    {
        logger.info("Click on download benefit pdf");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, downloadBenefitReportButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(downloadBenefitReportButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }
}
