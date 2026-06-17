package com.oniricam.client;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;


public abstract class BaseClient {
    protected static final String BASE_URL = "http://localhost:8080/oniricam/";
    protected RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }
    static {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}