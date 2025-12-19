package Steps;

import POJO.Order;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class OrderSteps {
    private static final String createOrGetOrderRequest = "/api/v1/orders";
    private static final String cancelOrderRequest = "/api/v1/orders/cancel";

    @Step("Создание заказа")
    public static ValidatableResponse createOrder(Order order) {
        return given()
                .contentType("application/json")
                .body(order)
                .when()
                .post(createOrGetOrderRequest)
                .then();
    }

    @Step("Получить список заказов")
    public ValidatableResponse getOrderList() {
        return given()
                .contentType("application/json")
                .when()
                .get(createOrGetOrderRequest)
                .then();
    }

    @Step("Отменить заказ")
    public static ValidatableResponse cancelOrder(int orderId) {
        return given()
                .contentType("application/json")
                .when()
                .put(cancelOrderRequest)
                .then();
    }
}