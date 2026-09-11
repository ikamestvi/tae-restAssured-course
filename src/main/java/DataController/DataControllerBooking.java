package DataController;

import Models.BookingRequestModel;
import Models.SpecBookingDates;
import Models.SpecBookingRequestModel;

public class DataControllerBooking {

    public SpecBookingRequestModel getSpecBookingRequestModel(){
        SpecBookingRequestModel  specBookingRequestModel = new SpecBookingRequestModel();
        SpecBookingDates specBookingDates = new SpecBookingDates();


        specBookingRequestModel.setFirstname("ika");
        specBookingRequestModel.setLastname("mestv");
        specBookingRequestModel.setTotalprice(455);
        specBookingRequestModel.setDepositpaid(true);
        specBookingRequestModel.setAdditionalneeds("Breakfast");


        specBookingDates.setCheckin("2026-09-11");
        specBookingDates.setCheckout("2026-09-20");


        specBookingRequestModel.setBookingdates(specBookingDates);

        return specBookingRequestModel;
    }
}
