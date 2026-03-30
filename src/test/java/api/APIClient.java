package api;

import Utils_API.RequestSpec;
import io.restassured.response.Response;
import pojo.Booking;

import static io.restassured.RestAssured.given;

public class APIClient {

    public Response createBooking(Booking booking) {
        return given()
                .spec(RequestSpec.getRequestSpec())
                .body(booking)
                .post("/booking");
    }

    public Response getBooking(int id) {
        return given()
                .spec(RequestSpec.getRequestSpec())
                .get("/booking/" + id);
    }

    public Response deleteBooking(int id, String token) {
        return given()
                .spec(RequestSpec.getRequestSpec())
                .header("Cookie", "token=" + token)
                .delete("/booking/" + id);
    }
}