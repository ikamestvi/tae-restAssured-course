package Calls.Booking;

import Models.BookingRequestModel;
import Models.SpecBookingRequestModel;
import Specification.SpecificationBooking;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BookingCalls {
    public Response AddBooking(SpecBookingRequestModel specBookingRequestModel){
        return given()
                .spec(SpecificationBooking.requestSpecification())
                .body(specBookingRequestModel)
                .when()
                .post()
                .then()
                .extract().response();
    }



    public Response GetBooking(int bookingId){
        return given()
                .spec(SpecificationBooking.requestSpecification())
                .when()
                .get("/"+bookingId)
                .then()
                .extract().response();
    }
}
