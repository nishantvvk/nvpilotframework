package org.psource.testhelper;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.psource.base.BaseClass;
import org.psource.constants.BaseConstant;
import org.psource.tests.PSourceRegressionUITest;
import org.psource.utils.LoggerClass;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;

public class ApiTestHelper extends BaseClass {

    private static final Logger logger = LoggerClass.getLogger(PSourceRegressionUITest.class);

    public ApiTestHelper(WebDriver driver) {
        this.driver = driver;
    }

    public void addBenefitPutAPI()
    {
        RestAssured.baseURI = BaseConstant.BASE_URL;
        Response response =
                given()
                        .header("Authorization", "Bearer " + get())
                        .when()
                        .get(BaseConstant.ADD_PLAN_URL)
                        .then()
                        .statusCode(200)
                        .body("benefits.size()", greaterThan(0))
                        .extract().response();

        logger.info("User benefits: " + response.asPrettyString());
    }
}
