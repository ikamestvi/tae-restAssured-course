package Specification;

import Utils.Config;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class SpecificationBooking {
    public static RequestSpecification requestSpecification(){
        return new RequestSpecBuilder()
                .setBaseUri(Config.BASE_URL)
                .setBasePath(Config.BASE_PATH)
                .setContentType(ContentType.JSON)
                .build();
    }
}
