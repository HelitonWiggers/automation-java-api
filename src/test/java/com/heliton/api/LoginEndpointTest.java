package com.heliton.api;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.*;

@Epic("Autenticação")
@Feature("Login de Usuário")
@Severity(SeverityLevel.CRITICAL)
@Owner("Heliton Wiggers")
@DisplayName("Testes de autenticação no endpoint /auth/login")
public class LoginEndpointTest extends BaseTest {

    @Test
    @Story("Login com credenciais válidas")
    @Description("Verifica se o login retorna token e usuário quando as credenciais estão corretas.")
    @Severity(SeverityLevel.BLOCKER)
    void deveFazerLoginComSucesso() {
        given()
                .contentType(JSON)
                .body("""
                {
                    "username": "emilys",
                    "password": "emilyspass"
                }
            """)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("username", equalTo("emilys"));
    }

    @Test
    @Story("Login com usuário ou senha incorretos")
    @Description("Deve retornar erro 400 quando as credenciais forem inválidas.")
    @Severity(SeverityLevel.NORMAL)
    void deveFalharComCredenciaisInvalidas() {
        given()
                .contentType(JSON)
                .body("""
                {
                    "username": "usuarioInvalido",
                    "password": "senhaErrada"
                }
            """)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(400)
                .body("message", notNullValue());
    }

    @Test
    @Story("Login com campo obrigatório ausente")
    @Description("Deve retornar erro ao tentar logar sem informar o campo 'password'.")
    @Severity(SeverityLevel.NORMAL)
    void deveFalharComCampoAusente() {
        given()
                .contentType(JSON)
                .body("""
                {
                    "username": "emilys"
                }
            """)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(400)
                .body("message", containsString("password"));
    }

    @Test
    @Story("Login com JSON malformado")
    @Description("Deve retornar erro ao tentar logar com JSON inválido no corpo da requisição.")
    @Severity(SeverityLevel.MINOR)
    void deveFalharComJsonMalformado() {
        given()
                .contentType(JSON)
                .body("{ \"user\": \"emilys\", \"pass\": \"emilyspass\" }") // JSON incorreto
                .when()
                .post("/auth/login")
                .then()
                .statusCode(400);
    }
}
