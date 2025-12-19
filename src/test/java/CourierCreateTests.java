import pojo.Courier;
import steps.CourierSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Issue;
import io.qameta.allure.junit4.DisplayName;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.apache.http.HttpStatus.*;

import static org.hamcrest.Matchers.equalTo;

public class CourierCreateTests extends BaseTest {
    private CourierSteps courierSteps;
    private Courier courier;

    @Before
    public void startUp() {
        courier = new Courier();
        courierSteps = new CourierSteps();
        courier.setLogin(RandomStringUtils.randomAlphabetic(8));
        courier.setPassword(RandomStringUtils.randomAlphabetic(8));
        courier.setFirstName(RandomStringUtils.randomAlphabetic(8));
    }

    @After
    public void tearDown() {
        Integer courierId = courierSteps
                .loginCourier(courier)
                .extract()
                .body()
                .path("id");
        if (courierId != null) {
            CourierSteps.deleteCourier(courierId);
        }
    }

    @Test
    @DisplayName("Создание курьера с валидными данными login, password")
    @Description("Создание нового курьера на ручку '/api/v1/courier' с ответом 'ok: true'")
    public void createCourierWithValidDataTest() {
        courierSteps
                .createCourier(courier)
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Создание курьера с валидными данными без firstName")
    @Description("Возможность создания нового курьера на ручку '/api/v1/courier' без firstName с ожидаемым ответом 'ok: true'")
    public void createCourierWithoutFirstNameTest() {
        courier.setFirstName("");
        courierSteps
                .createCourier(courier)
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Невозможность создания двух курьеров с одним логином")
    @Description("Невозможно создать дубликат курьера на ручку '/api/v1/courier' с ожидаемым ответом 'message: Этот логин уже используется'")
    @Issue("Здесь была бы ссылка на баг-репорт на несоответствие текста ошибки")
    public void createCourierWithExistingLogin() {
        courierSteps
                .createCourier(courier)
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));
        courierSteps
                .createCourier(courier)
                .statusCode(SC_CONFLICT)
                .body("message", equalTo("Этот логин уже используется"));
    }

    @Test
    @DisplayName("Невозможность создания курьера без логина")
    @Description("Невозможность создания нового курьера на ручку '/api/v1/courier' без логина с ожидаемым ответом 'Недостаточно данных для создания учетной записи'")
    public void createCourierWithoutLoginTest() {
        courier.setLogin("");
        courierSteps
                .createCourier(courier)
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Невозможность создания курьера без пароля")
    @Description("Невозможность создания нового курьера на ручку '/api/v1/courier' без пароля с ожидаемым ответом 'Недостаточно данных для создания учетной записи'")
    public void createCourierWithoutPasswordTest() {
        courier.setPassword("");
        courierSteps
                .createCourier(courier)
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
}