import pojo.Order;
import steps.OrderSteps;
import org.junit.Before;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.List;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)

public class OrderCreateTests extends BaseTest {
    private Order order;
    private OrderSteps orderSteps;
    private List<String> color;

    public OrderCreateTests(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters(name = "Цвет самоката: {0}")
    public static Object[][] choiceColor() {
        return new Object[][]{
                {Arrays.asList("BLACK")},
                {Arrays.asList("GRAY")},
                {Arrays.asList("BLACK", "GRAY")},
                {Arrays.asList()},
        };
    }

    @Before
    public void startUp() {
        order = new Order();
        orderSteps = new OrderSteps();
        order
                .setFirstName("Ягами")
                .setLastName("Лайт")
                .setAddress("Токио, Канто, ул. Киры, д. 666.")
                .setMetroStation("6")
                .setPhone("+7 800 355 35 35")
                .setRentTime(3)
                .setDeliveryDate("2025-07-12")
                .setComment("Только не дотрагивайся до моей тетради");
    }

    @After
    public void tearDown() {
        int orderId = OrderSteps
                .createOrder(order)
                .extract()
                .body()
                .path("track");
        OrderSteps.cancelOrder(orderId);
    }

    @Test
    @DisplayName("Создание заказа с разными цветами")
    @Description("Создание заказа с разными цветами на ручку '/api/v1/orders' с телом ответа track!=0")
    public void orderCreateTest() {
        OrderSteps
                .createOrder(order)
                .statusCode(SC_CREATED)
                .body("track", notNullValue());
    }
}