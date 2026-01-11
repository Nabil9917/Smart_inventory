package de.hsos.swa.product;

import io.quarkus.test.TestTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Testklasse für die REST-Schnittstellen des Produkt-Managements.
 * Diese Tests überprüfen die CRUD-Funktionalitäten für Produkte.
 *
 * @author Nabeel Elamaireh, Mohammed Al-ozair
 */
@QuarkusTest
class ProductResourceTest {

    /**
     * Holt ein Authentifizierungs-Token von Keycloak, um autorisierte Anfragen an die API zu senden.
     *
     * @return Ein gültiges JWT-Token als String.
     */
    private String getAuthToken() {
        return given()
                .contentType(ContentType.URLENC)
                .formParam("client_id", "smart-inventory")
                .formParam("client_secret", "smart-inventory-secret")
                .formParam("grant_type", "password")
                .formParam("username", "warehouse_manager")
                .formParam("password", "pass2")
                .when()
                .post("http://localhost:8180/realms/quarkus/protocol/openid-connect/token")
                .then()
                .statusCode(200)
                .extract().path("access_token");
    }

    /**
     * Testet das Abrufen aller Produkte.
     * Erwartet eine erfolgreiche Antwort mit einer nicht leeren Liste.
     */
    @Test
    void testGetAllProducts() {
        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .when().get("/products")
                .then()
                .statusCode(200)
                .body("$", not(empty()));
    }

    /**
     * Testet das Erstellen eines neuen Produkts.
     * Erwartet eine erfolgreiche Erstellung mit dem angegebenen Namen.
     */
    @Test
    void testCreateProduct() {
        String newProduct = "{ \"name\": \"Test Product\", \"description\": \"This is a test\" }";

        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .contentType(ContentType.JSON)
                .body(newProduct)
                .when().post("/products")
                .then()
                .statusCode(201)
                .body("name", is("Test Product"));
    }

    /**
     * Testet das Aktualisieren eines bestehenden Produkts.
     * Erwartet eine erfolgreiche Aktualisierung mit dem neuen Namen.
     */
    @Test
    @TestTransaction
    void testUpdateProduct() {
        Long productId = 1L;
        String updatedProduct = "{ \"name\": \"Updated Product\", \"description\": \"Updated description\" }";

        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .pathParam("id", productId)
                .contentType(ContentType.JSON)
                .body(updatedProduct)
                .when().put("/products/{id}")
                .then()
                .statusCode(200)
                .body("name", is("Updated Product"));
    }

    /**
     * Testet das Löschen eines Produkts und die zugehörigen Inventareinträge.
     * Erwartet eine erfolgreiche Antwort mit Statuscode 204 (No Content).
     */
    @Test
    @TestTransaction
    void testDeleteProduct() {
        Long productId = 1L;

        // Löscht das Inventar-Eintrag für das Produkt
        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .pathParam("id", productId)
                .when().delete("/inventory/{id}")
                .then()
                .statusCode(204);

        // Löscht das Produkt
        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .pathParam("id", productId)
                .when().delete("/products/{id}")
                .then()
                .statusCode(204);
    }
}
