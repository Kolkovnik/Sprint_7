package steps;

import pojo.Order;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class OrderSteps {
    private static final String CREATE_OR_GET_ORDER_REQUEST = "/api/v1/orders";
    private static final String CANCEL_ORDER_REQUEST = "/api/v1/orders/cancel";

    @Step("Создание заказа")
    public static ValidatableResponse createOrder(Order order) {
        return given()
                .contentType("application/json")
                .body(order)
                .when()
                .post(CREATE_OR_GET_ORDER_REQUEST)
                .then();
    }

    @Step("Получить список заказов")
    public ValidatableResponse getOrderList() {
        return given()
                .contentType("application/json")
                .when()
                .get(CREATE_OR_GET_ORDER_REQUEST)
                .then();
    }

    @Step("Отменить заказ")
    public static ValidatableResponse cancelOrder(int orderId) {
        return given()
                .contentType("application/json")
                .queryParam("track", orderId)
                .when()
                .put(CANCEL_ORDER_REQUEST)
                .then();
    }
}