package Utils_API;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import Utils_API.RequestSpec;

public class BaseTest_API {

    @BeforeClass
    public void setup() {
        RestAssured.requestSpecification = RequestSpec.getRequestSpec();
    }
}