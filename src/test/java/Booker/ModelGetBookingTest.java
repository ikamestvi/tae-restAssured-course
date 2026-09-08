package Booker;

import Models.BookingDates;
import Models.BookingRequestModel;
import booker.BookingClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ModelGetBookingTest {
    //Deserialization
    @Test
    public void modelCreateAndGetBooking(){
        String firstname = "ika" + System.currentTimeMillis();
        String lastname = "mestvi" + System.currentTimeMillis();
        int totalprice = 100 + (int) (Math.random() * 900);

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

        //post მეთოდი სადაც ვქმნით ახალ იუზერს
        Response postResponse = bookingClient.createBookingModel(bookingRequestModel);
        postResponse.then().statusCode(200);

        int bookingId = postResponse.jsonPath().getInt("bookingid");


        //Get მეთოდი სადაც მოგვაქვს მოდელის გამოყენებით იუზერი
        Response getResponse  = bookingClient.getBooking(bookingId);
        getResponse.then().statusCode(200);

        BookingRequestModel bookingResponse = getResponse.as(BookingRequestModel.class);


        //შემოწმება
        assertEquals(firstname, bookingResponse.getFirstname());
        assertEquals(lastname, bookingResponse.getLastname());
        assertEquals(totalprice, bookingResponse.getTotalprice());
        assertEquals("Breakfast", bookingResponse.getAdditionalneeds());


        assertEquals("2026-09-10", bookingResponse.getBookingdates().getCheckin());
        assertEquals("2026-09-15", bookingResponse.getBookingdates().getCheckout());
    }

}
