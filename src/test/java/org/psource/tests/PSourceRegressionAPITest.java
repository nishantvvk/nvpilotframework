package org.psource.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.Logger;
import org.psource.base.BaseClass;
import org.psource.constants.BaseConstant;
import org.psource.utils.LoggerClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PSourceRegressionAPITest extends BaseClass {
    private static final Logger logger = LoggerClass.getLogger(PSourceRegressionUITest.class);


    @Test(dependsOnMethods = {"PSourceRegressionUITest.addEmployeeBenefitsTest"}, alwaysRun = true)
    public void addDentalBenefitAPITest() {


        }
}
