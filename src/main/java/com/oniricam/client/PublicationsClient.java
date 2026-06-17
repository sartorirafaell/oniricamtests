package com.oniricam.client;

import com.oniricam.model.PublicationsModel;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
public class PublicationsClient extends BaseClient {

    private static final String PUBLICATIONS_ENDPOINT = "/publications";
    private static final String HEALTH_CHECK_ENDPOINT = "/publications/healthCheck";

    public Response listarPublicacoes() {
        return given()
                .spec(getRequestSpec())
                .when()
                .get(PUBLICATIONS_ENDPOINT)
                .thenReturn();
    }

    public Response criarPublicacao(PublicationsModel publication) {
        return given()
                .spec(getRequestSpec())
                .body(publication)
                .when()
                .post(PUBLICATIONS_ENDPOINT)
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