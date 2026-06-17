package com.oniricam.client;

import com.oniricam.model.SubscribersModel;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class SubscribersClient extends BaseClient {
    private static final String SUBSCRIBERS_ENDPOINT = "/subscribers";
    private static final String HEALTH_CHECK_ENDPOINT = "/subscribers/healthCheck";
    public Response listarAssinantes() {
        return given()
                .spec(getRequestSpec())
                .when()
                .get(SUBSCRIBERS_ENDPOINT)
                .thenReturn();
    }
    public Response cadastrarAssinante(SubscribersModel subscriber) {
        return given()
                .spec(getRequestSpec())
                .body(subscriber)
                .when()
                .post(SUBSCRIBERS_ENDPOINT)
                .thenReturn();
    }
    public Response healthCheck() {
        return given()
                .spec(getRequestSpec())
                .when()
                .get(HEALTH_CHECK_ENDPOINT)
                .thenReturn();
    }
}