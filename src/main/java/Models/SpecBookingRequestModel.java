package Models;


import lombok.Data;

@Data
public class SpecBookingRequestModel {
    private String firstname;
    private String lastname;
    private int totalprice;
    private boolean depositpaid;
    private SpecBookingDates bookingdates;
    private String additionalneeds;
}
