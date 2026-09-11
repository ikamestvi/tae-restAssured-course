package Booker;

import DataController.DataControllerBooking;
import Models.BookingRequestModel;
import Models.SpecBookingRequestModel;
import Steps.BookingSteps;
import org.testng.annotations.Test;

public class hw3SpecBookerTest {
    BookingSteps bookingSteps = new BookingSteps();

    DataControllerBooking dataControllerBooking = new DataControllerBooking();



    @Test
    public void createAndCheckBooking(){
        SpecBookingRequestModel specBookingRequestModel = dataControllerBooking.getSpecBookingRequestModel();

        bookingSteps
                .setData(specBookingRequestModel)
                .addBook()
                .getBooking()
                .checkBooking();
    }
}
