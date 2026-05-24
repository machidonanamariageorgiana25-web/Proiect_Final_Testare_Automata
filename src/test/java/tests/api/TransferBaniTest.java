package tests.api;

import baseTest.BaseTestApi;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class TransferBaniTest extends BaseTestApi {
    @Test
    public void transferBani() {
        RestAssured.given()
                // Trimitem parametrii necesari pentru transfer prin Query Params
                .queryParam("fromAccountId", "13344")
                .queryParam("toAccountId", "16896")
                .queryParam("amount", "100")
                .when()
                .post("/transfer")
                .then()
                .log().all()
                .statusCode(200);
    }
}

