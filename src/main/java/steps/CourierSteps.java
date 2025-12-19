package steps;

import pojo.Courier;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class CourierSteps {
    private static final String CREATE_COURIER_REQUEST = "/api/v1/courier";
    private static final String LOGIN_COURIER_REQUEST = "/api/v1/courier/login";

    @Step("Создание курьера")
    public ValidatableResponse createCourier(Courier courier) {
        return given()
                .contentType("application/json")
                .body(courier)
                .when()
                .post(CREATE_COURIER_REQUEST)
                .then();
    }

    @Step("Логин курьера")
    public ValidatableResponse loginCourier(Courier courier) {
        return given()
                .contentType("application/json")
                .body(courier)
                .when()
                .post(LOGIN_COURIER_REQUEST)
                .then();
    }

    @Step("Удаление курьера")
    public static ValidatableResponse deleteCourier(int courierId) {
        return given()
                .contentType("application/json")
                .when()
                .delete(CREATE_COURIER_REQUEST + "/" + courierId)
                .then();
    }
}