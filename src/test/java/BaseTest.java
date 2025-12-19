import io.restassured.RestAssured;
import org.junit.Before;

public class BaseTest {
    @Before
    public void setUpUrl() {
        RestAssured.baseURI= "https://qa-scooter.praktikum-services.ru/";
//        RestAssured.filters(new AllureRestAssured());
//        RestAssured.defaultParser = io.restassured.parsing.Parser.JSON;
    }
}