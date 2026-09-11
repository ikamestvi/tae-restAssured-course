package Booker;

import booker.BookingClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

public class BookingTest {

    @Test
    public void createBookingTest(){
        String firstname = "ika" + System.currentTimeMillis();
        String lastname = "mestvi" + System.currentTimeMillis();
        int totalprice = 100 + (int)(Math.random() * 900);


        BookingClient bookingClient = new BookingClient();

        Response response = bookingClient.createBooking(firstname, lastname, totalprice);

        response.then().statusCode(200);

        int bookingId = response.jsonPath().getInt("bookingid");
        assertTrue(bookingId>0);

        System.out.println("Booking ID: " + bookingId);
    }
}
