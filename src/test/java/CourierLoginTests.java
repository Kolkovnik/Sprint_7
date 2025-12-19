import pojo.Courier;
import steps.CourierSteps;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTests extends BaseTest {
    private CourierSteps courierSteps;
    private Courier courier;

    @Before
    public void startUp() {
        courier = new Courier();
        courierSteps = new CourierSteps();
        courier.setLogin(RandomStringUtils.randomAlphabetic(8));
        courier.setPassword(RandomStringUtils.randomAlphabetic(8));
        courierSteps.createCourier(courier);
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
    @DisplayName("Успешная авторизация курьера с валидными данными login, password")
    @Description("Успешная авторизация курьера на ручку '/api/v1/courier/login' со значением id!=null")
    public void loginCourierWithValidDataTest() {
        courierSteps
                .loginCourier(courier)
                .statusCode(SC_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Успешная авторизация курьера с валидными данными login, password, firstName")
    @Description("Успешная авторизация курьера на ручку '/api/v1/courier/login' со значением id!=null")
    public void loginCourierWithValidDataAndFirstNameTest() {
        courier.setFirstName(RandomStringUtils.randomAlphabetic(8));
        courierSteps
                .loginCourier(courier)
                .statusCode(SC_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Невозможность авторизации курьера с пустым логином")
    @Description("Невозможность авторизации курьера на ручку '/api/v1/courier/login' без логина")
    public void loginCourierWithoutLoginTest() {
        courier.setLogin("");
        courierSteps
                .loginCourier(courier)
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Невозможность авторизации курьера с пустым паролем")
    @Description("Невозможность авторизации курьера на ручку '/api/v1/courier/login' без пароля")
    public void loginCourierWithoutPasswordTest() {
        courier.setPassword("");
        courierSteps
                .loginCourier(courier)
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Невозможность авторизации курьера с некорректным логином")
    @Description("Невозможность авторизации курьера на ручку '/api/v1/courier/login' с некорректным логином")
    public void loginCourierWithInvalidLoginTest() {
        courier.setLogin("gofdnakgufa");
        courierSteps
                .loginCourier(courier)
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Невозможность авторизации курьера с некорректным паролем")
    @Description("Невозможность авторизации курьера на ручку '/api/v1/courier/login' с некорректным паролем")
    public void loginCourierWithInvalidPasswordTest() {
        courier.setPassword("723485982");
        courierSteps
                .loginCourier(courier)
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}