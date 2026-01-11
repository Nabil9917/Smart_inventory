package de.hsos.swa.order;

import io.quarkus.test.TestTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Testklasse für die REST-Schnittstellen des Order-Managements.
 * Diese Tests überprüfen die CRUD-Funktionalitäten für Bestellungen.
 *
 *   @author Nabeel Elamaireh, Mohammed Al-ozair
 */
@QuarkusTest
class OrderResourceTest {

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
     * Testet das Abrufen aller Bestellungen.
     * Erwartet eine erfolgreiche Antwort mit einer nicht leeren Liste.
     */
    @Test
    @TestTransaction
    void testGetAllOrders() {
        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .when().get("/orders")
                .then()
                .statusCode(200)
                .body("$", not(empty()));
    }

    /**
     * Testet das Erstellen einer neuen Bestellung.
     * Erwartet eine erfolgreiche Erstellung mit Status "CREATED".
     */
    @Test
    @TestTransaction
    void testCreateOrder() {
        String newOrder = "{ \"orderDate\": \"2025-02-09\", \"deliveryDate\": \"2025-02-15\", \"status\": \"CREATED\", \"items\": [ { \"productId\": 2, \"quantity\": 10 } ] }";

        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .contentType(ContentType.JSON)
                .body(newOrder)
                .when().post("/orders")
                .then()
                .statusCode(201)
                .body("status", is("CREATED"));
    }

    /**
     * Testet das Aktualisieren einer Bestellung.
     * Erstellt zunächst ein Produkt, ein Inventar und eine Bestellung, bevor die Bestellung aktualisiert wird.
     * Erwartet eine erfolgreiche Aktualisierung mit dem neuen Status "SHIPPED".
     */
    @Test
    @TestTransaction
    void testUpdateOrder() {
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
                .statusCode(201);

        String newOrder = "{ \"orderDate\": \"2025-02-09\", \"deliveryDate\": \"2025-02-15\", \"status\": \"CREATED\", \"items\": [{ \"productId\": " + productIdLong + ", \"quantity\": 2 }] }";

        Number orderId = given()
                .header("Authorization", "Bearer " + getAuthToken())
                .contentType(ContentType.JSON)
                .body(newOrder)
                .when().post("/orders")
                .then()
                .statusCode(201)
                .extract().path("id");

        Long orderIdLong = orderId.longValue();

        String updatedOrder = "{ \"orderDate\": \"2025-02-09\", \"deliveryDate\": \"2025-02-18\", \"status\": \"SHIPPED\", \"items\": [{ \"productId\": " + productIdLong + ", \"quantity\": 3 }] }";

        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .pathParam("id", orderIdLong)
                .contentType(ContentType.JSON)
                .body(updatedOrder)
                .when().put("/orders/{id}")
                .then()
                .statusCode(200)
                .body("status", is("SHIPPED"));
    }

    /**
     * Testet das Löschen einer Bestellung anhand ihrer ID.
     * Erwartet eine erfolgreiche Antwort mit Statuscode 204 (No Content).
     */
    @Test
    @TestTransaction
    void testDeleteOrder() {
        Long orderId = 1L;

        given()
                .header("Authorization", "Bearer " + getAuthToken())
                .pathParam("id", orderId)
                .when().delete("/orders/{id}")
                .then()
                .statusCode(204);
    }
}
