import POJO.Courier;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.Before;
import Steps.CourierSteps;

public class BaseTest {
    @Before
    public void setUpUrl() {
        RestAssured.baseURI= "https://qa-scooter.praktikum-services.ru/";
//        RestAssured.filters(new AllureRestAssured());
//        RestAssured.defaultParser = io.restassured.parsing.Parser.JSON;
    }
}