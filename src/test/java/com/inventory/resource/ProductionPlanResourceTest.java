package com.inventory.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class ProductionPlanResourceTest {

    @Test
    void shouldGetProductionPlan() {
        RestAssured
            .given()
            .when()
            .get("/api/production-plan")
            .then()
            .statusCode(200)
            .body(notNullValue());
    }
}
