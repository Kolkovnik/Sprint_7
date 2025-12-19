package Steps;

import POJO.Courier;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class CourierSteps {
    private static final String createCourierRequest = "/api/v1/courier";
    private static final String loginCourierRequest = "/api/v1/courier/login";

    @Step("Создание курьера")
    public ValidatableResponse createCourier(Courier courier) {
        return given()
                .contentType("application/json")
                .body(courier)
                .when()
                .post(createCourierRequest)
                .then();
    }

    @Step("Логин курьера")
    public ValidatableResponse loginCourier(Courier courier) {
        return given()
                .contentType("application/json")
                .body(courier)
                .when()
                .post(loginCourierRequest)
                .then();
    }

    @Step("Удаление курьера")
    public static ValidatableResponse deleteCourier(int courierId) {
        return given()
                .contentType("application/json")
                .when()
                .delete(createCourierRequest + "/" + courierId)
                .then();
    }
}