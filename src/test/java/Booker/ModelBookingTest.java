package Booker;

import Models.BookingDates;
import Models.BookingRequestModel;
import booker.BookingClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;



public class ModelBookingTest {
    //serialization Test
    @Test
    public void modelBookingTest(){
        String firstname = "ika" + System.currentTimeMillis();
        String lastname = "mestvi" + System.currentTimeMillis();
        int totalprice = 100 + (int)(Math.random() * 900);


        BookingDates bookingDates = new BookingDates(
                "2026-09-10",
                "2026-09-15"
        );


        BookingRequestModel bookingRequestModel = new BookingRequestModel(
                firstname,
                lastname,
                totalprice,
                true,
                bookingDates,
                "Breakfast"
        );


        BookingClient bookingClient = new BookingClient();
        Response response = bookingClient.createBookingModel(bookingRequestModel);

        response.then().statusCode(200);

        int bookingId = response.jsonPath().getInt("bookingid");
        assertTrue(bookingId>0);

        assertEquals(firstname, response.jsonPath().getString("booking.firstname"));
        assertEquals(lastname, response.jsonPath().getString("booking.lastname"));
        assertEquals(totalprice, response.jsonPath().getInt("booking.totalprice"));
        System.out.println("Booking ID: " + bookingId);
    }
}
