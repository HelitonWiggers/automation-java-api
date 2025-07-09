package com.heliton.api;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@Epic("Gerenciamento de Usuários")
@Feature("Endpoint /users")
@Owner("Heliton Wiggers")
@DisplayName("Testes do endpoint de usuários")
public class UsersEndpointTest extends BaseTest {

    @Test
    @Story("Listar usuários")
    @Description("Verifica se a listagem de usuários retorna uma lista não vazia.")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Deve listar usuários com sucesso")
    void deveListarUsuarios() {
        when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("users", not(empty()));
    }

    @Test
    @Story("Verificar existência de usuário específico")
    @Description("Valida se o usuário com username 'emilys' está presente na lista retornada.")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Deve conter o usuário 'emilys'")
    void deveConterUsuarioEmily() {
        when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("users.username", hasItem("emilys"));
    }
}
