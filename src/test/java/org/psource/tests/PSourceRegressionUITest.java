package org.psource.tests;

import org.apache.logging.log4j.Logger;
import org.psource.base.BaseClass;
import org.psource.constants.BaseConstant;
import org.psource.testhelper.AssertLogger;
import org.psource.utils.LoggerClass;
import org.psource.utils.WaitUtils;
import org.testng.annotations.*;

@Parameters({"browser"})
public class PSourceRegressionUITest extends BaseClass {

    private static final Logger logger = LoggerClass.getLogger(PSourceRegressionUITest.class);
    long ssnForEmployee;

    @BeforeClass
    public void setUpTest(@Optional("chrome") String browser) {
        setUp(browser);
        logger.info("Current log path: " + System.getProperty("dynamic.log.name"));
        logger.info("Starting PlanSource Regression UI test");
    }

    @Test
    public void enrollEmployeeTest() {
        logger.debug("Assert that Login Page is loaded successfully?!");
        AssertLogger.assertTrue(logger, WaitUtils.waitForTitle(driver, BaseConstant.LOGIN_PAGE_TITLE, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING), "Login Page not loaded successfully!");
        logger.info("Putting username and password in the textboxes.");
        loginPage.loginPSPortal(BaseConstant.TEST_USERNAME, BaseConstant.TEST_PASSWORD);
        logger.info("Check if login is successful!");
        boolean isLoginSuccessful = WaitUtils.waitForTitle(driver, BaseConstant.EMPLOYEE_PAGE_TITLE, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        logger.debug("Assert if login is successful & Employee dashboard page is loaded");
        AssertLogger.assertTrue(logger, isLoginSuccessful, "Login was not successful. The Employee dashboard page did not Load!!");
    }

    @Test(dependsOnMethods = "enrollEmployeeTest")
    public void addEmployeeDetailsTest() {
        logger.debug("Assert if dashboard page is loaded & title matches");
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, employeePage.getDashboardPageTitle(), BaseConstant.BASIC_WAIT_TIMEOUT), "Dashboard page not loaded!");
        logger.debug("Assert if dashboard page is loaded & validate text on the page");
        AssertLogger.assertEquals(logger, employeePage.getDashboardPageTitleText(), BaseConstant.DASHBOARD_VALIDATE_TEXT, "Employee dashboard is not loaded successfully");
        logger.info("Clicking on the add new employee link");
        employeePage.clickAddNewEmployeeLink();
        logger.debug("Assert if add new employee page text is right!");
        AssertLogger.assertEquals(logger, employeePage.getAddEmployeeTitleText(), BaseConstant.ADD_EMPLOYEE_VALIDATE_TEXT, "Add Employee details form header does not match");
        logger.info("Adding password text");
        employeePage.enterEmployeePassword(BaseConstant.ADD_EMPLOYEE_PASSWORD);
        logger.info("Adding first name text");
        employeePage.enterEmployeeFirstName(testBaseHelper.appendRandomString(BaseConstant.ADD_EMPLOYEE_FIRST_NAME, BaseConstant.NAME_RANDOM_SIZE));
        logger.info("Adding last name text");
        employeePage.enterEmployeeLastName(testBaseHelper.appendRandomString(BaseConstant.ADD_EMPLOYEE_LAST_NAME, BaseConstant.NAME_RANDOM_SIZE));
        logger.info("Adding ssn text");
        ssnForEmployee = testBaseHelper.generateSSNRandomText();
        employeePage.enterSSN(String.valueOf(ssnForEmployee));
        logger.info("Adding Address 1");
        employeePage.enterAddress1(BaseConstant.ADD_EMPLOYEE_ADDRESS_1);
        logger.info("Adding city details");
        employeePage.enterCity(BaseConstant.ADD_EMPLOYEE_CITY);
        logger.info("Adding state details");
        employeePage.enterState(BaseConstant.ADD_EMPLOYEE_STATE);
        logger.info("Adding zipcode details");
        employeePage.enterZipCode(BaseConstant.ADD_EMPLOYEE_ZIPCODE);
        logger.info("Adding country details");
        employeePage.enterCountry(BaseConstant.ADD_EMPLOYEE_COUNTRY);
        logger.info("Adding cellphone details");
        employeePage.enterCellphone(testBaseHelper.generateRandomNumber(BaseConstant.PHONE_NUMBER_RANDOM_SIZE));
        logger.info("Adding birthdate");
        employeePage.enterBirthdate(BaseConstant.ADD_EMPLOYEE_BIRTHDATE);
        logger.info("Adding gender details");
        employeePage.selectGenderByValue(BaseConstant.GENDER_MALE);
        logger.info("Adding marital status");
        employeePage.selectMaritalStatusByValue(BaseConstant.MARITAL_STATUS_MARRIED);
        logger.info("Adding hire date");
        employeePage.enterHireDate(testBaseHelper.getDateTwoDaysAgoAsPlainString());
        logger.info("Adding eligible start date");
        employeePage.enterBenefitStartDate(testBaseHelper.getDateTwoDaysAgoAsPlainString());
        logger.info("Select employment type");
        employeePage.selectEmploymentTypeByValue(BaseConstant.EMPLOYEE_TYPE_FULL);
        logger.info("Select location type");
        employeePage.selectLocationByValue(BaseConstant.EMPLOYEE_LOCATION_SCA);
        logger.info("Adding current salary");
        employeePage.enterCurrentSalary(BaseConstant.ADD_CURRENT_SALARY);
        logger.info("Adding benefit salary");
        employeePage.enterBenefitSalary(BaseConstant.ADD_BENEFIT_SALARY);
        logger.info("Click on Save Employee button");
        employeePage.clickSaveEmployeeDetails();
        logger.debug("Check if enrollment page is loaded");
        AssertLogger.assertTrue(logger, WaitUtils.waitForTitle(driver, BaseConstant.EMPLOYEE_ENROLLMENT_PAGE_TITLE, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING), "Enrollment page not loaded!");
        logger.debug("Check if enrollment page components are loaded");
    }

    @Test(dependsOnMethods = "addEmployeeDetailsTest")
    public void newHireFamilyEnrollTest() {
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, enrollmentPage.getNewHireEnrollmentLink(), BaseConstant.BASIC_WAIT_TIMEOUT),"Hire family enrollment link not present!");
        logger.info("Click on new hire enrollment");
        enrollmentPage.clickNewHireEnrollmentLink();
        logger.debug("Check if get started button is visible");
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, enrollmentPage.getGetStartedButton(), BaseConstant.EXTENDED_WAIT_TIMEOUT),"Started button is not visible!");
        logger.info("Click on get started button");
        WaitUtils.hardWait(driver, BaseConstant.MINOR_WAIT_TIMEOUT);
        enrollmentPage.clickGetStartedButton();
        logger.debug("Check if review family button is visible");
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, addDependentPage.getReviewFamilyButton(), BaseConstant.BASIC_WAIT_TIMEOUT),"Review family button not visible");
        logger.info("Click on review family button");
        addDependentPage.clickReviewFamilyButton();
        logger.debug("Check if add family member link is visible");
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, addDependentPage.getAddFamilyMemberLink(), BaseConstant.BASIC_WAIT_TIMEOUT),"Add family member link is not visible");
        logger.info("Click on add family member link");
        addDependentPage.clickAddFamilyMemberLink();
        logger.debug("Check if add family dependent info page is loaded");
        AssertLogger.assertTrue(logger, WaitUtils.waitForTitle(driver, BaseConstant.FAMILY_DEPENDENT_INFO_PAGE_TITLE, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING),"Family dependent info page not loaded!");
        logger.info("Add family member first name");
        String familyMemberFirstName = testBaseHelper.appendRandomString(BaseConstant.ADD_FAMILY_MEMBER_FIRST_NAME, BaseConstant.NAME_RANDOM_SIZE);
        addDependentPage.addFamilyMemberFirstName(familyMemberFirstName);
        logger.info("Add family member last name");
        String familyMemberLastName = testBaseHelper.appendRandomString(BaseConstant.ADD_FAMILY_MEMBER_LAST_NAME, BaseConstant.NAME_RANDOM_SIZE);
        addDependentPage.addFamilyMemberLastName(familyMemberLastName);
        logger.info("Select gender from dropdown");
        addDependentPage.selectGenderByValue("F");
        logger.info("Add birthdate of family member");
        addDependentPage.addBirthdateFamilyMember(BaseConstant.ADD_FAMILY_MEMBER_BIRTHDATE);
        logger.info("Select relationship from dropdown");
        addDependentPage.selectRelationshipByValue("spouse");
        logger.info("Click on save information button");
        addDependentPage.clickSaveFamilyMemberInfo();
        logger.debug("Validate that dependent info is saved successfully");
        WaitUtils.hardWait(driver, BaseConstant.MINOR_WAIT_TIMEOUT);
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, addDependentPage.getFamilyInfoSavedConfirmation(), BaseConstant.EXTENDED_WAIT_TIMEOUT), "Dependent info not saved successfully");
        AssertLogger.assertTrue(logger, addDependentPage.getFamilyInfoSavedConfirmationText().equalsIgnoreCase(BaseConstant.DEPENDENT_INFO_SAVE_CONFIRMATION), "Saved confirmation alert mismatch");
        logger.debug("Validate that family name saved successfully");
        AssertLogger.assertTrue(logger, enrollmentPage.addedFamilyMemberDetailsGetText().contains(familyMemberFirstName + " " + familyMemberLastName), "Added family details mismatch");
    }

    @Test(dependsOnMethods = "newHireFamilyEnrollTest")
    public void addEmployeeBenefitsTest() {
        logger.info("Click on shop for benefits button");
        selectPlanPage.clickShopForBenefitsButton();
        logger.debug("Check if Current Benefit Elections page is loaded");
        AssertLogger.assertTrue(logger, WaitUtils.waitForTitle(driver, BaseConstant.MY_BENEFIT_INFO_PAGE_TITLE, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING), "Current Benefit Elections page is not loaded");
        logger.info("Click on Medical benefits button");
        selectPlanPage.clickMedicalBenefitShopPlanButton();
        logger.debug("Validate that select your medical plan page is loaded");
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, selectPlanPage.getSelectMedicalPlanHeading(),BaseConstant.EXTENDED_WAIT_TIMEOUT), "Selected medical plan page is not visible");
        AssertLogger.assertEquals(logger,selectPlanPage.getSelectMedicalPlanHeadingText(),BaseConstant.SELECT_MEDICAL_PLAN_PAGE_HEADING, "Selecting medical plan header does not match");
        logger.info("Click on update cart button");
        selectPlanPage.clickUpdateCartPlanButton();
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, selectPlanPage.getHealthPlanQuestionPrompt(),BaseConstant.EXTENDED_WAIT_TIMEOUT), "Update cart page not loaded completely");
        AssertLogger.assertTrue(logger, selectPlanPage.getHealthPlanQuestionPromptText().contains(BaseConstant.MEDICAL_PLAN_HSA_QUESTION_TEXT),"Question text does not match");
        selectPlanPage.selectHealthPlanYesRadio();
        selectPlanPage.clickNextPageButton();
        selectPlanPage.clickSavePlanButton();
        logger.info("Navigate to add benefit page");
        selectPlanPage.clickToBenefitsPageButton();
        WaitUtils.hardWait(driver, BaseConstant.MINOR_WAIT_TIMEOUT);
        logger.info("Click on Voluntary benefits button");
        WaitUtils.hardWait(driver, BaseConstant.MINOR_WAIT_TIMEOUT);
        selectPlanPage.clickVoluntaryEmployeeShopPlanButton();
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, selectPlanPage.getVoluntaryPlanPageTitle(),BaseConstant.EXTENDED_WAIT_TIMEOUT),"Voluntary plan heading not present");
        AssertLogger.assertTrue(logger, selectPlanPage.getVoluntaryPlanPageTitleText().equalsIgnoreCase(BaseConstant.VOLUNTARY_PLAN_TITLE_TEXT),"Voluntary plan heading does not match");
        logger.info("Select the amount for Voluntary benefit");
        selectPlanPage.selectVoluntaryPlanAmountDropdownByValue(BaseConstant.VOLUNTARY_PLAN_AMOUNT);
        selectPlanPage.clickUpdateCartPlanButton();
        logger.debug("Validate that the confirmation pop-up appears");
        AssertLogger.assertTrue(logger, WaitUtils.isElementVisible(driver, selectPlanPage.getVoluntaryPlanConfirmationPopup(),BaseConstant.EXTENDED_WAIT_TIMEOUT), "Confirmation pop-up does not appear");
        selectPlanPage.clickVoluntaryPlanPopupConfirmButton();
        logger.info("Navigate to add benefit page");
        testBaseHelper.refreshPage();
        selectPlanPage.clickToBenefitsPageButton();
    }

    @AfterClass
    public void closeTest() {
        tearDown();
    }
}
