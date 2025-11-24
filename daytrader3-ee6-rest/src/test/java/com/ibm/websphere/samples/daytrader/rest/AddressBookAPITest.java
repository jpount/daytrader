/**
 * REST Assured API tests for AddressBook JAX-RS endpoint
 *
 * Tests preserve EXISTING API behavior - endpoints, responses, status codes.
 * NO production code modifications!
 *
 * Tests the REST API at: /addresses (from @Path annotation)
 *
 * Generated: 2025-11-20
 */
package com.ibm.websphere.samples.daytrader.rest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("AddressBook REST API Tests")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class AddressBookAPITest {

    private static final String BASE_URL = "http://localhost:8080/daytrader-rest";
    private static final String ADDRESSES_PATH = "/addresses";

    @BeforeAll
    void setup() {
        // Configure REST Assured for this API
        RestAssured.baseURI = BASE_URL;
        RestAssured.basePath = ADDRESSES_PATH;
    }

    // ========== GET /addresses Tests ==========

    @Test
    @DisplayName("GET /addresses - Returns all addresses as JSON")
    void testGetAllAddresses_ReturnsJsonList() {
        // Test EXISTING behavior - GET all addresses

        given()
            .accept("application/json")
        .when()
            .get()
        .then()
            .statusCode(200)
            .contentType("application/json")
            .body("addresses", notNullValue())
            .body("addresses", hasSize(greaterThan(0)));
    }

    @Test
    @DisplayName("GET /addresses - Returns expected address structure")
    void testGetAllAddresses_ReturnsExpectedStructure() {
        // Test EXISTING JSON structure

        Response response = given()
            .accept("application/json")
        .when()
            .get()
        .then()
            .statusCode(200)
            .extract()
            .response();

        // Verify response has addresses array (existing structure)
        assertNotNull(response.jsonPath().getList("addresses"));
    }

    @Test
    @DisplayName("GET /addresses - Contains Entry1 from static initialization")
    void testGetAllAddresses_ContainsInitializedEntries() {
        // Test EXISTING static initialization behavior

        given()
            .accept("application/json")
        .when()
            .get()
        .then()
            .statusCode(200)
            .body("addresses.entryName", hasItem("Entry1"));
    }

    // ========== GET /addresses/search/{searchstring} Tests ==========

    @Test
    @DisplayName("GET /addresses/search/Entry1 - Returns matching addresses")
    void testSearchAddresses_Entry1_ReturnsMatches() {
        // Test EXISTING search functionality

        given()
            .accept("application/json")
        .when()
            .get("/search/Entry1")
        .then()
            .statusCode(200)
            .contentType("application/json")
            .body("addresses", notNullValue())
            .body("addresses.entryName", hasItem(startsWith("Entry1")));
    }

    @Test
    @DisplayName("GET /addresses/search/Entry - Returns all Entry* addresses")
    void testSearchAddresses_Entry_ReturnsAllMatches() {
        // Test EXISTING search with partial match

        given()
            .accept("application/json")
        .when()
            .get("/search/Entry")
        .then()
            .statusCode(200)
            .body("addresses", hasSize(5));  // Entry1, Entry2, Entry3, Entry4, Entry5
    }

    @Test
    @DisplayName("GET /addresses/search/NoMatch - Returns empty list")
    void testSearchAddresses_NoMatch_ReturnsEmptyList() {
        // Test EXISTING behavior with no matches

        given()
            .accept("application/json")
        .when()
            .get("/search/NonExistentEntry")
        .then()
            .statusCode(200)
            .body("addresses", hasSize(0));
    }

    // ========== GET /addresses/{entryName} Tests ==========

    @Test
    @DisplayName("GET /addresses/Entry1 - Returns specific address")
    void testGetAddress_Entry1_ReturnsAddress() {
        // Test EXISTING get by entry name

        given()
            .accept("application/json")
        .when()
            .get("/Entry1")
        .then()
            .statusCode(200)
            .body("entryName", equalTo("Entry1"))
            .body("zip", equalTo("12345"))
            .body("city", equalTo("City"));
    }

    @Test
    @DisplayName("GET /addresses/NonExistent - Returns null or 204")
    void testGetAddress_NonExistent_ReturnsNullOr204() {
        // Test EXISTING behavior for missing entry

        Response response = given()
            .accept("application/json")
        .when()
            .get("/NonExistentEntry")
        .then()
            .extract()
            .response();

        // Accept either null response or 204 (existing behavior)
        assertTrue(
            response.getStatusCode() == 204 || response.body().asString().equals("null"),
            "Should return null or 204 for non-existent entry"
        );
    }

    // ========== Content Negotiation Tests ==========

    @Test
    @DisplayName("GET /addresses - Accept JSON - Returns JSON")
    void testGetAddresses_AcceptJson_ReturnsJson() {
        // Test EXISTING content negotiation

        given()
            .accept("application/json")
        .when()
            .get()
        .then()
            .statusCode(200)
            .contentType(containsString("application/json"));
    }

    // ========== Performance Tests ==========

    @Test
    @DisplayName("GET /addresses - Response time - Under 1 second")
    void testGetAddresses_ResponseTime_UnderOneSecond() {
        // Test EXISTING performance baseline

        given()
            .accept("application/json")
        .when()
            .get()
        .then()
            .statusCode(200)
            .time(lessThan(1000L));  // Should respond within 1 second
    }

    // ========== Data Validation Tests ==========

    @Test
    @DisplayName("GET /addresses - All addresses have required fields")
    void testGetAddresses_AllHaveRequiredFields() {
        // Test EXISTING data structure

        given()
            .accept("application/json")
        .when()
            .get()
        .then()
            .statusCode(200)
            .body("addresses.every { it.entryName != null }", equalTo(true))
            .body("addresses.every { it.zip != null }", equalTo(true));
    }

    // ========== Error Handling Tests ==========

    @Test
    @DisplayName("GET /addresses/search/ - Empty search string - Handles gracefully")
    void testSearchAddresses_EmptyString_HandlesGracefully() {
        // Test EXISTING error handling

        Response response = given()
            .accept("application/json")
        .when()
            .get("/search/")
        .then()
            .extract()
            .response();

        // Should not crash (existing behavior)
        assertTrue(response.getStatusCode() < 500, "Should not return server error");
    }

    // ========== Integration Test ==========

    @Test
    @DisplayName("Full workflow - Search then get specific - Works correctly")
    void testFullWorkflow_SearchThenGet() {
        // Test EXISTING workflow

        // Step 1: Search for entries
        Response searchResponse = given()
            .accept("application/json")
        .when()
            .get("/search/Entry1")
        .then()
            .statusCode(200)
            .extract()
            .response();

        // Step 2: Get specific entry
        given()
            .accept("application/json")
        .when()
            .get("/Entry1")
        .then()
            .statusCode(200)
            .body("entryName", equalTo("Entry1"));
    }
}
