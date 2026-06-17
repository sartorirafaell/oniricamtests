package com.oniricam.tests;

import com.oniricam.client.SubscribersClient;
import com.oniricam.data.factory.SubscriberDataFactory;
import com.oniricam.model.SubscribersModel;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;


@DisplayName("Testes de Assinantes")
public class SubscribersTest {
    private SubscribersClient subscribersClient;
    @BeforeEach
    void setUp() {
        subscribersClient = new SubscribersClient();
    }
    @Nested
    @DisplayName("Health Check")
    class HealthCheckTests {
        @Test
        @DisplayName("Deve retornar 200 quando serviço estiver no ar")
        void deveRetornarServicoNoAr() {
            Response response = subscribersClient.healthCheck();
            assertEquals(200, response.getStatusCode());
            assertNotNull(response.getBody().asString());
        }
    }
    @Nested
    @DisplayName("Listar Assinantes")
    class ListarAssinantesTests {
        @Test
        @DisplayName("Deve listar todos os assinantes com sucesso")
        void deveListarAssinantesComSucesso() {
            Response response = subscribersClient.listarAssinantes();
            response.then()
                    .statusCode(200)
                    .body("$", instanceOf(java.util.List.class));
        }
        @Test
        @DisplayName("Deve validar schema da resposta de listar assinantes")
        void deveValidarSchemaListarAssinantes() {
            Response response = subscribersClient.listarAssinantes();
            response.then()
                    .statusCode(200)
                    .body(matchesJsonSchemaInClasspath("schemas/listar_usuarios.json"));
        }
        @Test
        @DisplayName("Deve retornar resposta em tempo aceitável")
        void deveRetornarEmTempoAceitavel() {
            Response response = subscribersClient.listarAssinantes();
            assertTrue(response.getTime() < 5000,
                    "Tempo de resposta excedeu 5 segundos");
        }
    }
    @Nested
    @DisplayName("Cadastrar Assinante")
    class CadastrarAssinanteTests {
        @Test
        @DisplayName("Deve cadastrar assinante com dados válidos")
        void deveCadastrarAssinanteComSucesso() {
            SubscribersModel subscriber = SubscriberDataFactory.criarAssinanteValido();
            Response response = subscribersClient.cadastrarAssinante(subscriber);
            response.then()
                    .statusCode(201)
                    .body("email", equalTo(subscriber.getEmail()))
                    .body("firstname", equalTo(subscriber.getFirstname()))
                    .body("lastname", equalTo(subscriber.getLastname()));
        }
        @Test
        @DisplayName("Deve validar schema da resposta de cadastro")
        void deveValidarSchemaCadastroAssinante() {
            SubscribersModel subscriber = SubscriberDataFactory.criarAssinanteValido();
            Response response = subscribersClient.cadastrarAssinante(subscriber);
            response.then()
                    .statusCode(201)
                    .body(matchesJsonSchemaInClasspath("schemas/cadastro_de_usuario.json"));
        }
        @Test
        @DisplayName("Deve falhar ao cadastrar sem email")
        void deveFalharCadastroSemEmail() {
            SubscribersModel subscriber = SubscriberDataFactory.criarAssinanteSemEmail();
            Response response = subscribersClient.cadastrarAssinante(subscriber);
            assertEquals(400, response.getStatusCode());
        }
        @Test
        @DisplayName("Deve falhar ao cadastrar com email inválido")
        void deveFalharCadastroEmailInvalido() {
            SubscribersModel subscriber = SubscriberDataFactory.criarAssinanteEmailInvalido();
            Response response = subscribersClient.cadastrarAssinante(subscriber);
            assertEquals(400, response.getStatusCode());
        }
    }
}