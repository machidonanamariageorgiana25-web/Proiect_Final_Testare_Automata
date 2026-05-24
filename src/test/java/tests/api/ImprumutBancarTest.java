package tests.api;

import baseTest.BaseTestApi;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class ImprumutBancarTest extends BaseTestApi{

    @Test
    public void testCerereImprumutBancar() {
        RestAssured.given()
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .queryParam("amount", "500")
                .queryParam("downPayment", "50")
                .queryParam("fromAccountId", "24111")
                .when()
                .post("/requestLoan")
                .then()
                .log().all()
                .statusCode(200);
    }
    }


