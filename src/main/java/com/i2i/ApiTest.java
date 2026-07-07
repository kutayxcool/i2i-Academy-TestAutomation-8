package com.i2i;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiTest {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // TEST 1: GET - Tüm kullanıcıları getir
        System.out.println("=== TEST 1: GET /users ===");
        Response getResponse = given()
                .when()
                .get("/users")
                .then()
                .extract().response();

        System.out.println("Status Code: " + getResponse.getStatusCode());
        System.out.println("Response Time: " + getResponse.getTime() + " ms");
        System.out.println("Kullanıcı sayısı: " + getResponse.jsonPath().getList("$").size());

        if (getResponse.getStatusCode() == 200) {
            System.out.println("TEST 1 BAŞARILI ✓");
        } else {
            System.out.println("TEST 1 BAŞARISIZ ✗");
        }

        System.out.println();

        // TEST 2: GET - Tek kullanıcı getir
        System.out.println("=== TEST 2: GET /users/1 ===");
        Response getUserResponse = given()
                .when()
                .get("/users/1")
                .then()
                .extract().response();

        System.out.println("Status Code: " + getUserResponse.getStatusCode());
        System.out.println("Kullanıcı adı: " + getUserResponse.jsonPath().getString("name"));
        System.out.println("Email: " + getUserResponse.jsonPath().getString("email"));

        if (getUserResponse.getStatusCode() == 200) {
            System.out.println("TEST 2 BAŞARILI ✓");
        } else {
            System.out.println("TEST 2 BAŞARISIZ ✗");
        }

        System.out.println();

        // TEST 3: POST - Yeni kullanıcı oluştur
        System.out.println("=== TEST 3: POST /users ===");
        String requestBody = "{ \"name\": \"Kutay Kaya\", \"email\": \"kutay@i2i.com\", \"username\": \"kutayxcool\" }";

        Response postResponse = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .extract().response();

        System.out.println("Status Code: " + postResponse.getStatusCode());
        System.out.println("Oluşturulan ID: " + postResponse.jsonPath().getString("id"));
        System.out.println("Oluşturulan isim: " + postResponse.jsonPath().getString("name"));

        if (postResponse.getStatusCode() == 201) {
            System.out.println("TEST 3 BAŞARILI ✓");
        } else {
            System.out.println("TEST 3 BAŞARISIZ ✗");
        }

        System.out.println();
        System.out.println("=== TÜM TESTLER TAMAMLANDI ===");
    }
}