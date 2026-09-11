package Steps;

import Calls.Booking.BookingCalls;
import Models.SpecBookingRequestModel;
import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;

public class BookingSteps extends CommonBookingSteps<BookingSteps, SpecBookingRequestModel>{
    private final BookingCalls bookingCalls = new BookingCalls();

    private int bookingId;

    private Response bookingResponse;


    public BookingSteps addBook(){
        Response response = bookingCalls.AddBooking(data);
        System.out.println("STATUS CODE: " + response.statusCode());
        System.out.println("RESPONSE BODY: " + response.asPrettyString());

        assertEquals(response.statusCode(), 200, "book ვერ შეიქმნა");
        bookingId=response.jsonPath().getInt("bookingid");
        return  this;
    }



    public BookingSteps getBooking(){
        bookingResponse = bookingCalls.GetBooking(bookingId);
        assertEquals(bookingResponse.statusCode(), 200, "book ვერ შეიქმნა");
        return this;
    }



    public BookingSteps checkBooking(){
        assertEquals(bookingResponse.jsonPath().getString("firstname"), data.getFirstname(), "firstname არ ემთხვევა");
        assertEquals(bookingResponse.jsonPath().getString("lastname"), data.getLastname(), "lastname არ ემთხვევა");
        assertEquals(bookingResponse.jsonPath().getInt("totalprice"), data.getTotalprice(), "totalprice არ ემთხვევა");

        return this;
    }


    public BookingSteps Auth(){
        return  this;
    }


    public BookingSteps Delete(){
        return  this;
    }
}
