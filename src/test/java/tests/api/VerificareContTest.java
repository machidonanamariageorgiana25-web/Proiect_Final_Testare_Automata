package tests.api;

import baseTest.BaseTestApi;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

public class VerificareContTest extends BaseTestApi {

    @Test
    public void contInexistent() {

        RestAssured
                .given()
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .when()
                .get("/accounts/92765")
                .then()
                .log().all()
                .statusCode(400)
                // Verificăm dacă corpul răspunsului conține mesajul corect de eroare
                .body(Matchers.containsString("Could not find account #92765"));
    }
}
