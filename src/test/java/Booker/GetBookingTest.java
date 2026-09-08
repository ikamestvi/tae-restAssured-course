package Booker;
import Models.BookingDates;
import Models.BookingRequestModel;
import booker.BookingClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertNotNull;




public class GetBookingTest {
    @Test(priority =1, description = "საიტზე არსებული აიდებიდან რენდომად შერჩეული იუზერის მონაცემების წამოღება")
    public void getBooking(){
        BookingClient bookingClient = new BookingClient();
        int randomId = bookingClient.getBookingIds();
        Response response = bookingClient.getBooking(randomId);

        response.then().statusCode(200);

        assertNotNull(response.jsonPath().getString("firstname"));
        assertNotNull(response.jsonPath().getString("lastname"));
        assertNotNull(response.jsonPath().getInt("totalprice"));


        System.out.println("id: " + randomId);
        System.out.println("Status code: " + response.statusCode());
        System.out.println("Response: " + response.asPrettyString());
        System.out.println("");
    }



    @Test(priority = 2, description = "ჩემი შექმნილი იუზერის მონაცემების წამოღება და შემოწმება")
    public void createAndGetBooking(){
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
        Response postResponse = bookingClient.createBookingModel(bookingRequestModel);
        int bookingId = postResponse.jsonPath().getInt("bookingid");

        Response getResponse = bookingClient.getBooking(bookingId);
        String name = getResponse.jsonPath().getString("firstname");
        String lname = getResponse.jsonPath().getString("lastname");

        assertEquals(firstname, name);
        assertEquals(lastname, lname);
    }
}
