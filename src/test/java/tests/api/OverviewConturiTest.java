package tests.api;

import baseTest.BaseTestApi;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

public class OverviewConturiTest extends BaseTestApi {
    @Test
    public void VizualizareConturiJohn() {
        RestAssured
                .given()
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .when()
                .get("/customers/12212/accounts")
                .then()
                .log().all()
                .statusCode(200)
                // Verificam ca lista de conturi contine date valide
                .body("$", Matchers.notNullValue())
                .body("[0].id", Matchers.notNullValue());
    }
}
