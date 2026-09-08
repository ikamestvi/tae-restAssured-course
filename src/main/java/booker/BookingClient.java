package booker;

import Models.BookingRequestModel;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class BookingClient {

    private static final String BASE_URL= "https://restful-booker.herokuapp.com";

    public Response createBooking(String firstName, String lastName, int totalPrice){
        String requestBody = """
                {
                "firstname": "%s",
                "lastname": "%s",
                "totalprice": %d,
                "depositpaid": true,
                "bookingdates": {
                    "checkin": "2026-09-10",
                    "checkout": "2026-09-15"
                },
                "additionalneeds": "Breakfast"
                }
                """.formatted(
                firstName,
                lastName,
                totalPrice
        );
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/booking")
                .then()
                .extract()
                .response();
    }

    public Response createBookingModel(BookingRequestModel booking){
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(booking)
                .when()
                .post("/booking")
                .then()
                .log().all()
                .extract()
                .response();
    }



    public Response getBooking(int bookingId){
        return given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking/"+bookingId)
                .then()
                .extract()
                .response();
    }


    public int getBookingIds(){
        Response idResponse = given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking/")
                .then()
                .extract()
                .response();


        List<Integer> bookingIds = idResponse.jsonPath().getList("bookingid", Integer.class);
        int randomIndex = (int)(Math.random() * bookingIds.size());

        return bookingIds.get(randomIndex);
    }



}
