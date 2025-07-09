package com.heliton.api;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.*;

@Epic("Produtos")
@Feature("Operações com Produtos")
@Owner("Heliton Wiggers")
@DisplayName("Testes do endpoint /products e /auth/products")
public class ProductsEndpointTest extends BaseTest {

    private String token;

    @BeforeEach
    void realizarLogin() {
        token = given()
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
                .extract()
                .path("accessToken");
    }

    @Test
    @Story("Buscar produtos autenticado")
    @Description("Valida se é possível buscar produtos com autenticação válida no endpoint /auth/products.")
    @Severity(SeverityLevel.CRITICAL)
    void deveBuscarProdutosComAutenticacao() {
        given()
                .header("Authorization", "Bearer " + token)
                .contentType(JSON)
                .when()
                .get("/auth/products")
                .then()
                .statusCode(200)
                .body("products", notNullValue());
    }

    @Test
    @Story("Buscar produtos sem autenticação")
    @Description("Valida se a API retorna erro 401 ao buscar produtos sem fornecer token.")
    @Severity(SeverityLevel.NORMAL)
    void deveFalharBuscarProdutosSemToken() {
        given()
                .contentType(JSON)
                .when()
                .get("/auth/products")
                .then()
                .statusCode(401)
                .body("message", equalTo("Access Token is required"));
    }

    @Test
    @Story("Buscar produto por ID")
    @Description("Consulta de produto público por ID deve retornar os dados esperados com status 200.")
    @Severity(SeverityLevel.CRITICAL)
    void deveBuscarProdutoPorId() {
        given()
                .contentType(JSON)
                .when()
                .get("/products/1")
                .then()
                .statusCode(200)
                .body("title", notNullValue())
                .body("price", greaterThan(0.0f));
    }

    @Test
    @Story("Produto não encontrado")
    @Description("Consulta por ID inexistente deve retornar 404 com mensagem apropriada.")
    @Severity(SeverityLevel.MINOR)
    void deveRetornar404ProdutoNaoEncontrado() {
        given()
                .contentType(JSON)
                .when()
                .get("/products/0")
                .then()
                .statusCode(404)
                .body("message", equalTo("Product with id '0' not found"));
    }

    @Test
    @Story("Criar novo produto")
    @Description("Valida a criação de um novo produto via POST com sucesso.")
    @Severity(SeverityLevel.BLOCKER)
    void deveCriarProdutoComSucesso() {
        given()
                .contentType(JSON)
                .body("""
                {
                    "title": "Perfume Oil",
                    "description": "Mega Discount",
                    "price": 13,
                    "discountPercentage": 8.4,
                    "rating": 4.26,
                    "stock": 65,
                    "brand": "Impression of Acqua Di Gio",
                    "category": "fragrances",
                    "thumbnail": "https://i.dummyjson.com/data/products/11/thumnail.jpg"
                }
            """)
                .when()
                .post("/products/add")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo("Perfume Oil"));
    }
}
