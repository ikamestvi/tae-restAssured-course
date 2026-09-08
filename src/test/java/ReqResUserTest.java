import Models.userModel;
import ReqRes.ReqResClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import java.util.List;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;



public class ReqResUserTest {
    @Test
    public void userTest(){
        int page = 2;

        ReqResClient reqResClient = new ReqResClient();
        Response response = reqResClient.getUsers(page);

        List<userModel> users = response.jsonPath().getList("data", userModel.class);
        assertFalse(users.isEmpty());

        for(userModel user : users){
            assertTrue(user.getEmail().contains("@"), "იმეილი არ შეიცავს @"+user.getId());
            assertFalse(user.getFirst_name().isEmpty(), "სახელი არის ცარიელი"+user.getId());
            assertFalse(user.getLast_name().isEmpty(), "გვარი არის ცარიელი"+user.getId());
        }
    }
}
