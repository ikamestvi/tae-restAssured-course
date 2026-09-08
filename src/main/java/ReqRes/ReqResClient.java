package ReqRes;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;




public class ReqResClient {
    private static final String BASE_URL = "https://reqres.in";


    public Response getUsers(int page){
        return given()
                .baseUri(BASE_URL)
                .queryParam("page", page)
                .when()
                .get("/get/users")
                .then()
                .extract()
                .response();
    }
}
