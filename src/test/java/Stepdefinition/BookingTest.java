package Stepdefinition;

import Utils_API.BaseTest_API;
import api.APIClient;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import pojo.Booking;
import org.testng.Assert;
import org.testng.annotations.Test;
import Utils_API.Auth_Util;
import pojo.BookingDates;

public class BookingTest extends BaseTest_API {

    @Given("User test Booking deletion functionality")
    public void user_test_booking_deletion_functionality() {

        String token = Auth_Util.getToken();

        APIClient client = new APIClient();

        Response response = client.deleteBooking(1, token);

        Assert.assertEquals(response.getStatusCode(), 201);
    }

    @Test
    @Given("User test Booking creation functionality")
    public void user_test_booking_creation_functionality() {

        Booking booking = new Booking();
        booking.firstname = "John";
        booking.lastname = "Doe";
        booking.totalprice = 100;
        booking.depositpaid = true;
        BookingDates dates = new BookingDates();
        dates.checkin = "2024-01-01";
        dates.checkout = "2024-01-05";

        booking.bookingdates = dates;

        // optional but recommended
        booking.additionalneeds = "Breakfast";

        APIClient client = new APIClient();

        Response response = client.createBooking(booking);

        Assert.assertEquals(response.getStatusCode(), 200);
    }



}