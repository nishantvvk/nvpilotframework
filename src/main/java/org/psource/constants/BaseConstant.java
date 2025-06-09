package org.psource.constants;

public class BaseConstant {
    //URL's & paths plansource dev
    public static final String BASE_URL     = "https://partner-dev-benefits.plansource.com";
    public static final String ADD_PLAN_URL = "/v1/self_service/cart/coverages";
    public static final String REFERER_URL  = "/subscriber/benefits/current/plan/319900164?orgBenefitId=121137668";
    public static final String DOWNLOAD_DIR = System.getProperty("user.dir") + "/output/downloads";

    // Login Credentials for plansource dev login page
    public static final String TEST_USERNAME     = "plansource_test_admin";
    public static final String TEST_PASSWORD     = "password123";

    // Page Titles to validate in @Test
    public static final String LOGIN_PAGE_TITLE                 = "PlanSource Login";
    public static final String EMPLOYEE_PAGE_TITLE              = "Dashboard";
    public static final String EMPLOYEE_ENROLLMENT_PAGE_TITLE   = "Employee Profile";
    public static final String FAMILY_DEPENDENT_INFO_PAGE_TITLE = "New Dependent - Testing Plansource Client Benefits";
    public static final String DEPENDENT_INFO_SAVE_CONFIRMATION = "Successfully saved your family member.";
    public static final String MY_BENEFIT_INFO_PAGE_TITLE       = "My Benefits - Testing Plansource Client Benefits";
    public static final String SELECT_MEDICAL_PLAN_PAGE_HEADING = "Select your Medical Plan";
    public static final String MEDICAL_PLAN_HSA_QUESTION_TEXT   = "When electing HSA contributions for the upcoming plan year do you intend on contributing at least";
    public static final String VOLUNTARY_PLAN_TITLE_TEXT          = "Voluntary Employee Life: Employee Life - Omaha";
    public static final String CHECKOUT_BENEFIT_CONFIRMATION_TEXT = "Congratulations. You have completed the new hire enrollment process and confirmed your benefits.";

    // Employee & Dependent details
    public static final String DASHBOARD_VALIDATE_TEXT    = "Manage Employees";
    public static final String ADD_EMPLOYEE_VALIDATE_TEXT = "Add Employee";
    public static final String ADD_EMPLOYEE_PASSWORD      = "P!anS0urc3";
    public static final String ADD_EMPLOYEE_FIRST_NAME    = "NVT";
    public static final String ADD_EMPLOYEE_LAST_NAME     = "VVK";
    public static final String ADD_EMPLOYEE_ADDRESS_1     = "New BLR";
    public static final String ADD_EMPLOYEE_CITY          = "Atlantic City";
    public static final String ADD_EMPLOYEE_ZIPCODE       = "08401";
    public static final String ADD_EMPLOYEE_STATE         = "New Jersey";
    public static final String ADD_EMPLOYEE_COUNTRY       = "United States";
    public static final String ADD_EMPLOYEE_BIRTHDATE     = "19-07-1995";
    public static final String GENDER_MALE                = "M";
    public static final String GENDER_FEMALE              = "F";
    public static final String MARITAL_STATUS_MARRIED     = "M";
    public static final String MARITAL_STATUS_SINGLE      = "S";
    public static final String EMPLOYEE_TYPE_FULL         = "F";
    public static final String EMPLOYEE_LOCATION_SCA      = "SCA";
    public static final String ADD_CURRENT_SALARY         = "150000";
    public static final String ADD_BENEFIT_SALARY         = "30000";
    public static final String ADD_FAMILY_MEMBER_FIRST_NAME = "Mywife";
    public static final String ADD_FAMILY_MEMBER_LAST_NAME  = "wife";
    public static final String ADD_FAMILY_MEMBER_BIRTHDATE  = "12-11-1996";
    public static final String VOLUNTARY_PLAN_AMOUNT        = "4.0";

    // Timeouts & Random values
    public static final int MINOR_WAIT_TIMEOUT    = 8;
    public static final int BASIC_WAIT_TIMEOUT    = 15;
    public static final int EXTENDED_WAIT_TIMEOUT = 25;
    public static final int LONG_WAIT_TIMEOUT     = 45;
    public static final int BASIC_POLLING         = 500;
    public static final int EXTENDED_POLLING      = 1000;
    public static final Integer NAME_RANDOM_SIZE         = 3;
    public static final Integer PHONE_NUMBER_RANDOM_SIZE = 10;
}
