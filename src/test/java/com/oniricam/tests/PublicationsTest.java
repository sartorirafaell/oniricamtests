package com.oniricam.tests;

import com.oniricam.client.PublicationsClient;
import com.oniricam.data.factory.PublicationDataFactory;
import com.oniricam.model.PublicationsModel;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes de Publicações")
public class PublicationsTest {

    private PublicationsClient publicationsClient;

    @BeforeEach
    void setUp() {
        publicationsClient = new PublicationsClient();
    }

    @Nested
    @DisplayName("Health Check")
    class HealthCheckTests {

        @Test
        @DisplayName("Deve retornar 200 quando serviço estiver no ar")
        void deveRetornarServicoNoAr() {
            Response response = publicationsClient.healthCheck();

            assertEquals(200, response.getStatusCode());
        }
    }

    @Nested
    @DisplayName("Listar Publicações")
    class ListarPublicacoesTests {

        @Test
        @DisplayName("Deve listar todas as publicações com sucesso")
        void deveListarPublicacoesComSucesso() {
            Response response = publicationsClient.listarPublicacoes();

            response.then()
                    .statusCode(200)
                    .body("$", instanceOf(java.util.List.class));
        }

        @Test
        @DisplayName("Deve validar schema da resposta de listar publicações")
        void deveValidarSchemaListarPublicacoes() {
            Response response = publicationsClient.listarPublicacoes();

            response.then()
                    .statusCode(200)
                    .body(matchesJsonSchemaInClasspath("schemas/listar_produtos.json"));
        }
    }

    @Nested
    @DisplayName("Criar Publicação")
    class CriarPublicacaoTests {

        @Test
        @DisplayName("Deve criar publicação com dados válidos")
        void deveCriarPublicacaoComSucesso() {
            PublicationsModel publication = PublicationDataFactory.criarPublicacaoValida();

            Response response = publicationsClient.criarPublicacao(publication);

            response.then()
                    .statusCode(201)
                    .body("title", equalTo(publication.getTitle()))
                    .body("contentUrl", equalTo(publication.getContentUrl()))
                    .body("bannerUrl", equalTo(publication.getBannerUrl()));
        }

        @Test
        @DisplayName("Deve validar schema da resposta de criar publicação")
        void deveValidarSchemaCriarPublicacao() {
            PublicationsModel publication = PublicationDataFactory.criarPublicacaoValida();

            Response response = publicationsClient.criarPublicacao(publication);

            response.then()
                    .statusCode(201)
                    .body(matchesJsonSchemaInClasspath("schemas/cadastro_de_produto.json"));
        }

        @Test
        @DisplayName("Deve falhar ao criar publicação sem título")
        void deveFalharCriacaoSemTitulo() {
            PublicationsModel publication = PublicationDataFactory.criarPublicacaoSemTitulo();

            Response response = publicationsClient.criarPublicacao(publication);

            assertEquals(400, response.getStatusCode());
        }
    }
}
