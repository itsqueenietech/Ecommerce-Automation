package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    @Test
    public void verifyProductsAPI() {

        given()
        .when()
            .get("https://automationexercise.com/api/productsList")
        .then()
            .statusCode(200)
            .body("products.size()", greaterThan(0));
    }
}
