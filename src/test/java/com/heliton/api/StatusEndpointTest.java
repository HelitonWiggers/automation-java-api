package com.heliton.api;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@Epic("Status da Aplicação")
@Feature("Health Check")
@Owner("Heliton Wiggers")
@DisplayName("Testes de status da API")
public class StatusEndpointTest extends BaseTest {

    @Test
    @Story("Status /test")
    @Description("Verifica se o endpoint /test retorna status 200 e as chaves esperadas no corpo da resposta.")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Deve retornar status da aplicação com sucesso")
    void deveRetornarStatusDaAplicacao() {
        when()
                .get("/test")
                .then()
                .statusCode(200)
                .body("status", equalTo("ok"))
                .body("method", equalTo("GET"));
    }
}
