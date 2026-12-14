package ru.yandex.practicum.stellarburgers.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/api";

    static {
        RestAssured.baseURI = BASE_URL;
    }

    /**
     * Создаёт пользователя через API.
     */
    public Response createUser(String email, String password, String name) {
        return given()
                .header("Content-Type", "application/json")
                .body("{\"email\":\"" + email + "\",\"password\":\"" + password + "\",\"name\":\"" + name + "\"}")
                .when()
                .post("/auth/register")
                .then()
                .extract()
                .response();
    }

    /**
     * Логинит пользователя через API и возвращает Response с accessToken.
     */
    public Response loginUser(String email, String password) {
        return given()
                .header("Content-Type", "application/json")
                .body("{\"email\":\"" + email + "\",\"password\":\"" + password + "\"}")
                .when()
                .post("/auth/login")
                .then()
                .extract()
                .response();
    }

    /**
     * Удаляет пользователя через API по accessToken.
     */
    public void deleteUser(String accessToken) {
        given()
                .header("Authorization", accessToken)
                .when()
                .delete("/auth/user")
                .then()
                .statusCode(202);
    }
}