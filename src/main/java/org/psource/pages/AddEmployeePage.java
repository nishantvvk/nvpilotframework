package org.psource.pages;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.psource.constants.BaseConstant;
import org.psource.utils.LoggerClass;
import org.apache.logging.log4j.Logger;
import org.psource.utils.WaitUtils;

@Getter
public class AddEmployeePage {
    private final WebDriver driver;
    private static final Logger logger = LoggerClass.getLogger(AddEmployeePage.class);

    private final By dashboardPageTitle        = By.id("search_title");
    @Getter
    private final By addNewEmployeeLink        = By.xpath(".//*[@class = 'action' and contains(text(),'Add a New Employee')]");
    @Getter
    private final By addEmployeeTitle          = By.xpath(".//*[contains(@class,'card-body')]/div[@class = 'long-header d-none d-md-block']/h1");
    @Getter
    private final By employeePasswordTextBox   = By.id("password");
    @Getter
    private final By employeeFirstNameTextBox  = By.id("first_name");
    @Getter
    private final By employeeMiddleNameTextBox = By.id("middle_name");
    @Getter
    private final By employeeLastNameTextBox   = By.id("last_name");
    @Getter
    private final By employeeSSNTextBox        = By.id("ssn_text");
    @Getter
    private final By employeeAddress1TextBox   = By.id("address_1");
    @Getter
    private final By employeeAddress2TextBox   = By.id("address_2");
    @Getter
    private final By employeeCityTextBox       = By.id("city");
    @Getter
    private final By employeeStateTextBox      = By.id("stateTypeahead");
    @Getter
    private final By employeeZipTextBox        = By.id("zip_code");
    @Getter
    private final By employeeCountryTextBox    = By.id("countryTypeahead");
    @Getter
    private final By employeeCellPhoneTextBox  = By.id("cell_phone");
    @Getter
    private final By employeeBirthdateCalendar  = By.id("birthdate");
    @Getter
    private final By employeeGenderDropDown           = By.id("gender");
    @Getter
    private final By employeeMaritalStatusDropDown    = By.id("marital_status");
    @Getter
    private final By employeeHireDateCalendar         = By.id("hire_date");
    @Getter
    private final By employeeStartDateCalendar        = By.id("benefits_start_date");
    @Getter
    private final By employeeEmploymentLevelDropDown  = By.id("employment_level");
    @Getter
    private final By employeeLocationDropDown         = By.id("location");
    @Getter
    private final By employeeCurrentSalaryTextBox     = By.id("current_salary");
    @Getter
    private final By employeeBenefitSalaryTextBox     = By.id("benefit_salary");
    @Getter
    private final By employeePayrollScheduleDropDown  = By.id("org_payroll_id");
    private final By employeeSaveDetailsButton        = By.id("btn_save");
    @Getter
    private final By employeeDetailsConfirmationMessage = By.id("");

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getDashboardPageTitleText() {
        return driver.findElement(dashboardPageTitle).getText();
    }

    public String getAddEmployeeTitleText() {
        return driver.findElement(addEmployeeTitle).getText();
    }

    public void clickAddNewEmployeeLink() {
        logger.info("Clicking on Add New Employee Link");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, addNewEmployeeLink, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(addNewEmployeeLink).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void enterEmployeePassword(String password) {
        logger.info("Entering Employee Password");
        driver.findElement(employeePasswordTextBox).sendKeys(password);
    }

    public void enterEmployeeFirstName(String firstName) {
        logger.info("Entering Employee First Name");
        driver.findElement(employeeFirstNameTextBox).sendKeys(firstName);
    }

    public void enterEmployeeLastName(String lastName) {
        logger.info("Entering Employee Last Name");
        driver.findElement(employeeLastNameTextBox).sendKeys(lastName);
    }

    public void enterSSN(String ssn) {
        logger.info("Entering Employee SSN {} ", ssn);
        driver.findElement(employeeSSNTextBox).sendKeys(ssn);
    }

    public void enterAddress1(String address1) {
        logger.info("Entering Employee address1 {} ", address1);
        driver.findElement(employeeAddress1TextBox).sendKeys(address1);
    }

    public void enterCity(String city) {
        logger.info("Entering Employee city {} ", city);
        driver.findElement(employeeCityTextBox).sendKeys(city);
    }

    public void enterZipCode(String zipcode) {
        logger.info("Entering zipcode {} ", zipcode);
        driver.findElement(employeeZipTextBox).sendKeys(zipcode);
    }

    public void enterState(String state) {
        logger.info("Entering Employee state {} ", state);
        driver.findElement(employeeStateTextBox).sendKeys(state);
    }

    public void enterCountry(String country) {
        logger.info("Entering Employee country {} ", country);
        driver.findElement(employeeCountryTextBox).sendKeys(country);
    }

    public void enterCellphone(String cellphone) {
        logger.info("Entering Employee cellphone {} ", cellphone);
        driver.findElement(employeeCellPhoneTextBox).sendKeys(cellphone);
    }

    public void enterBirthdate(String birthdate) {
        logger.info("Entering Employee birthdate {} ", birthdate);
        driver.findElement(employeeBirthdateCalendar).sendKeys(birthdate);
    }

    public void selectGenderByValue(String gender) {
        logger.info("selecting Employee gender {} ", gender);
        driver.findElement(employeeGenderDropDown).click();
        new Select(driver.findElement(employeeGenderDropDown)).selectByValue(gender);
    }

    public void selectMaritalStatusByValue(String maritalStatus) {
        logger.info("selecting Employee maritalStatus {} ", maritalStatus);
        driver.findElement(employeeMaritalStatusDropDown).click();
        new Select(driver.findElement(employeeMaritalStatusDropDown)).selectByValue(maritalStatus);
    }

    public void enterHireDate(String hireDate) {
        logger.info("Entering Employee hire date {} ", hireDate);
        driver.findElement(employeeHireDateCalendar).sendKeys(hireDate);
    }

    public void enterBenefitStartDate(String benefitStartDate) {
        logger.info("Entering Employee benefit start date {} ", benefitStartDate);
        driver.findElement(employeeStartDateCalendar).sendKeys(benefitStartDate);
    }

    public void selectEmploymentTypeByValue(String employmentType) {
        logger.info("selecting employmentType {} ", employmentType);
        driver.findElement(employeeEmploymentLevelDropDown).click();
        new Select(driver.findElement(employeeEmploymentLevelDropDown)).selectByValue(employmentType);
    }

    public void selectLocationByValue(String location) {
        logger.info("selecting location {} ", location);
        driver.findElement(employeeLocationDropDown).click();
        new Select(driver.findElement(employeeLocationDropDown)).selectByValue(location);
    }

    public void enterCurrentSalary(String currentSalary) {
        logger.info("Entering Employee currentSalary {} ", currentSalary);
        driver.findElement(employeeCurrentSalaryTextBox).sendKeys(currentSalary);
    }

    public void enterBenefitSalary(String benefitSalary) {
        logger.info("Entering Employee benefitSalary {} ", benefitSalary);
        driver.findElement(employeeBenefitSalaryTextBox).sendKeys(benefitSalary);
    }

    public void clickSaveEmployeeDetails()
    {
        logger.info("Saving Employee details");
        boolean waitResult = WaitUtils.waitUntilClickable(driver, employeeSaveDetailsButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult)
            driver.findElement(employeeSaveDetailsButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

}
