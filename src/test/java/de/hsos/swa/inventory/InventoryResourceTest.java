package de.hsos.swa.inventory;

import io.quarkus.test.TestTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Testklasse für die REST-Schnittstellen des Inventory-Managements.
 * Diese Tests überprüfen die CRUD-Funktionalitäten für das Inventory-Management-Modul.
 *
 *
 * @author Nabeel Elamaireh, Mohammed Al-ozair
 */
@QuarkusTest
class InventoryResourceTest {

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
     * Testet das Abrufen aller Inventareinträge.
     * Erwartet eine erfolgreiche Antwort mit einer nicht leeren Liste.
     */
    @Test
    @TestTransaction
    void testGetAllInventory() {
        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .when().get("/inventory")
                .then()
                .statusCode(200)
                .body("$", not(empty()));
    }

    /**
     * Testet das Erstellen eines neuen Inventareintrags.
     * Erstellt zunächst ein Produkt, um dessen ID für das Inventar zu verwenden.
     * Erwartet eine erfolgreiche Erstellung mit der korrekten Menge.
     */
    @Test
    @TestTransaction
    void testCreateInventory() {
        String newProduct = "{ \"name\": \"Test Product\", \"description\": \"Test Description\" }";

        Number productId = given()
                .header("Authorization", "Bearer " + getAuthToken())
                .contentType(ContentType.JSON)
                .body(newProduct)
                .when().post("/products")
                .then()
                .statusCode(201)
                .extract().path("id");

        Long productIdLong = productId.longValue();

        String newInventory = "{ \"product\": { \"id\": " + productIdLong + " }, \"quantity\": 50, \"minStock\": 10, \"location\": 5 }";

        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .contentType(ContentType.JSON)
                .body(newInventory)
                .when().post("/inventory")
                .then()
                .statusCode(201)
                .body("quantity", is(50));
    }

    /**
     * Testet das Aktualisieren eines vorhandenen Inventareintrags.
     * Erstellt zunächst ein Produkt und ein Inventar, bevor die Menge aktualisiert wird.
     * Erwartet eine erfolgreiche Aktualisierung mit der neuen Menge.
     */
    @Test
    @TestTransaction
    void testUpdateInventory() {
        String newProduct = "{ \"name\": \"Test Product\", \"description\": \"Test Description\" }";

        Number productId = given()
                .header("Authorization", "Bearer " + getAuthToken())
                .contentType(ContentType.JSON)
                .body(newProduct)
                .when().post("/products")
                .then()
                .statusCode(201)
                .extract().path("id");

        Long productIdLong = productId.longValue();

        String newInventory = "{ \"product\": { \"id\": " + productIdLong + " }, \"quantity\": 50, \"minStock\": 10, \"location\": 5 }";

        Number inventoryId = given()
                .header("Authorization", "Bearer " + getAuthToken())
                .contentType(ContentType.JSON)
                .body(newInventory)
                .when().post("/inventory")
                .then()
                .statusCode(201)
                .extract().path("id");

        Long inventoryIdLong = inventoryId.longValue();

        String updatedInventory = "{ \"product\": { \"id\": " + productIdLong + " }, \"quantity\": 100, \"minStock\": 20, \"location\": 7 }";

        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .pathParam("id", inventoryIdLong)
                .contentType(ContentType.JSON)
                .body(updatedInventory)
                .when().put("/inventory/{id}")
                .then()
                .statusCode(200)
                .body("quantity", is(100));
    }

    /**
     * Testet das Löschen eines Inventareintrags anhand seiner ID.
     * Erwartet eine erfolgreiche Antwort mit Statuscode 204 (No Content).
     */
    @Test
    @TestTransaction
    void testDeleteInventory() {
        Long inventoryId = 1L;

        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .pathParam("id", inventoryId)
                .when().delete("/inventory/{id}")
                .then()
                .statusCode(204);
    }
}
