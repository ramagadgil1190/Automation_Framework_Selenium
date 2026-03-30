package Utils_API;
import Utils_API.RequestSpec;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class Auth_Util {

    public static String getToken() {
        Response response = given()
                .spec(RequestSpec.getRequestSpec())
                .body("{\"username\":\"admin\",\"password\":\"password123\"}")
                .post("/auth");

        return response.jsonPath().getString("token");
    }
}
