import pojo.Order;
import steps.OrderSteps;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.CoreMatchers.notNullValue;

public class GetOrderListTest extends BaseTest {
    private Order order;
    private OrderSteps orderSteps;

    @Before
    public void startUp() {
        order = new Order();
        orderSteps = new OrderSteps();
    }

    @Test
    @DisplayName("Получение списка всех заказов")
    @Description("Получение списка всех заказов на ручку '/api/v1/orders' со значением orders!=0")

    public void getOrderListTest() {
        orderSteps
                .getOrderList()
                .statusCode(SC_OK)
                .body("orders", notNullValue());
    }
}