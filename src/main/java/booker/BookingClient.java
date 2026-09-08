package booker;

import io.restassured.response.Response;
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
                .body(requestBody) .log().all()
                .when()
                .post("/booking")
                .then()
                .extract()
                .response();
    }
}
