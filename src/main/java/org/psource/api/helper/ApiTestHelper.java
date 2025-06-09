package org.psource.api.helper;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import io.restassured.RestAssured;
import org.psource.api.pojos.EnrollmentRequest;
import org.psource.constants.BaseConstant;

import java.util.HashMap;
import java.util.Map;

public class ApiTestHelper {

    private static final String BASE_URL = BaseConstant.BASE_URL + BaseConstant.ADD_PLAN_URL;
    private static final String REFERER  = BaseConstant.BASE_URL + BaseConstant.REFERER_URL;

    public static String convertPojoToJson(EnrollmentRequest request) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(request);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert POJO to JSON", e);
        }
    }

    public static Response sendPutRequest(String sessionId, EnrollmentRequest request) {
        Map<String, String> cookies = new HashMap<>();
        cookies.put("_session_id", sessionId);

        return RestAssured.given()
                .relaxedHTTPSValidation()
                .header("Referer", REFERER)
                .header("Content-Type", "application/json")
                .cookies(cookies)
                .body(convertPojoToJson(request))
                .when()
                .put(BASE_URL)
                .then()
                .extract()
                .response();
    }
}
