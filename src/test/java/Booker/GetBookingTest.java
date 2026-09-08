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



    @Test(priority = 2, description = "ჩემი შექმნილი იუზერის მონაცემების წამოღება და შემოწმება მოდელის გარეშე")
    public void createAndGetBooking() {
        String firstname = "ika" + System.currentTimeMillis();
        String lastname = "mestvi" + System.currentTimeMillis();
        int totalprice = 100 + (int) (Math.random() * 900);


        BookingClient bookingClient = new BookingClient();


        Response postResponse = bookingClient.createBooking(
                firstname,
                lastname,
                totalprice
        );


        postResponse.then().statusCode(200);
        int bookingId = postResponse.jsonPath().getInt("bookingid");
        assertNotNull(bookingId);


        //get წამოღება
        Response getResponse = bookingClient.getBooking(bookingId);
        getResponse.then().statusCode(200);


        String fname = getResponse.jsonPath().getString("firstname");
        String lname = getResponse.jsonPath().getString("lastname");
        int tprice = getResponse.jsonPath().getInt("totalprice");
        String additionalneeds = getResponse.jsonPath().getString("additionalneeds");


        assertEquals(firstname, fname);
        assertEquals(lastname, lname);
        assertEquals(totalprice, tprice);
        assertEquals("Breakfast", additionalneeds);


        System.out.println("id: " + getResponse);
        System.out.println("Status code: " + getResponse.statusCode());
        System.out.println("Response: " + getResponse.asPrettyString());
    }
}
