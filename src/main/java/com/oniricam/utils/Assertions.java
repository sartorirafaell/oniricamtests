package com.oniricam.utils;

import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

public class Assertions {

    public static void assertStatusCode(Response response, int expectedStatusCode) {
        assertEquals(expectedStatusCode, response.getStatusCode(),
                "Status code esperado: " + expectedStatusCode + ", mas foi: " + response.getStatusCode());
    }
    public static void assertResponseTimeBelow(Response response, long maxTimeMs) {
        assertTrue(response.getTime() < maxTimeMs,
                "Tempo de resposta excedeu " + maxTimeMs + "ms. Tempo atual: " + response.getTime() + "ms");
    }
    public static void assertFieldNotNull(Response response, String jsonPath) {
        assertNotNull(response.jsonPath().get(jsonPath),
                "Campo '" + jsonPath + "' não deveria ser nulo");
    }
}