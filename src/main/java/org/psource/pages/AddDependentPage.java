package org.psource.pages;

import lombok.Getter;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.psource.constants.BaseConstant;
import org.psource.utils.LoggerClass;
import org.psource.utils.WaitUtils;

@Getter
public class AddDependentPage {
    private final WebDriver driver;
    private static final Logger logger = LoggerClass.getLogger(AddDependentPage.class);
    @Getter
    private final By reviewFamilyButton                = By.id("submit_form");
    private final By addFamilyMemberLink               = By.id("AddDependentDiv");
    private final By familyMemberFirstNameTextBox      = By.id("first_name");
    private final By familyMemberLastNameTextBox       = By.id("last_name");
    private final By familyMemberGenderDropdown        = By.id("gender");
    private final By familyMemberBirthdateCalendar     = By.id("birthdate");
    private final By familyMemberRelationshipDropdown  = By.id("relationship");
    @Getter
    private final By familyMemberInfoSaveButton        = By.id("submit_form");
    @Getter
    private final By familyInfoSavedConfirmation       = By.xpath(".//*[@class = 'alert-message']/p");

    public AddDependentPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickReviewFamilyButton()
    {
        logger.info("Clicking on next review family button");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, reviewFamilyButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(reviewFamilyButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickAddFamilyMemberLink()
    {
        logger.info("Clicking on add family member link");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, addFamilyMemberLink, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(addFamilyMemberLink).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void addFamilyMemberFirstName(String firstName)
    {
        logger.info("Add family member first name {} ",firstName);
        driver.findElement(familyMemberFirstNameTextBox).sendKeys(firstName);
    }

    public void addFamilyMemberLastName(String lastName)
    {
        logger.info("Add family member last name {} ",lastName);
        driver.findElement(familyMemberLastNameTextBox).sendKeys(lastName);
    }

    public void selectGenderByValue(String gender) {
        logger.info("selecting Employee gender {} ", gender);
        driver.findElement(familyMemberGenderDropdown).click();
        new Select(driver.findElement(familyMemberGenderDropdown)).selectByValue(gender);
    }

    public void addBirthdateFamilyMember(String birthdate) {
        logger.info("Entering Employee birthdate {} ", birthdate);
        driver.findElement(familyMemberBirthdateCalendar).sendKeys(birthdate);
    }

    public void selectRelationshipByValue(String relation) {
        logger.info("selecting family member relationship {} ", relation);
        new Select(driver.findElement(familyMemberRelationshipDropdown)).selectByValue(relation);
    }

    public void clickSaveFamilyMemberInfo()
    {
        logger.info("Clicking on save family member info");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, familyMemberInfoSaveButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(familyMemberInfoSaveButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public String getFamilyInfoSavedConfirmationText() {
        logger.info("Get text from the alert message");
        return driver.findElement(familyInfoSavedConfirmation).getText();
    }
}
