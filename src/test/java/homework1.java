import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class homework1 {
    //პირველი დავალების სავარჯიშოები


    @Test(priority = 1, description = "გამოიძახეთ GET /api/users?page=1 და დაბეჭდეთ მიღებული Response Body.")
    public void usersPage(){
        Response response = RestAssured.get("https://reqres.in/api/users?page=1");
        System.out.println(response.asPrettyString());
    }


    @Test(priority = 2, description = "იგივე Request გაუშვით BDD სტილით given() / when() / then() და " +
            "გადაამოწმეთ, რომ Status Code არის 200.")
    public void usersPageBDD(){
        given().baseUri("https://reqres.in").when().get("/api/users?page=1")
                .then().statusCode(200);
    }



    @Test(priority = 3, description = "then().body() და Hamcrest equalTo()-ს გამოყენებით გადაამოწმეთ, რომ\n" +
            "Response-ში page = 1 და total_pages > 0.")
    public void PageCheck(){
        given().baseUri("https://reqres.in").when().get("/api/users?page=1")
                .then().body("page", equalTo(1)).body(
                        "total_pages", greaterThan(0));
    }



    @Test(priority = 4, description = "URL-ში ?page=2-ის ხელით მიწერის ნაცვლად გამოიყენეთ\n" +
            ".queryParam(“page”, 2) და გადაამოწმეთ, რომ Response-ში page = 2.")
    public void urlPageCheck(){
        given().baseUri("https://reqres.in")
                .queryParam("page",2)
                .when().get("/api/users")
                .then()
                .body("page", equalTo(2));
    }


    @Test(priority = 5, description = "jsonPath()-ის გამოყენებით Response-იდან წამოიღეთ: page, total_pages," +
            "პირველი მომხმარებლის id და email, მიღებული მნიშვნელობები დაბეჭდეთ კონსოლში.")
    public void responseConsolePrint(){

        Response response = RestAssured.get("https://reqres.in/api/users?page=1");

        int page= response.jsonPath().getInt("page");
        int totalPages = response.jsonPath().getInt("total_pages");

        int firstUserId = response.jsonPath().getInt("data[0].id");
        String firstUserEmail = response.jsonPath().getString("data[0].email");

        System.out.println("გვერდი: " + page + "\nყველა გვერდი: " + totalPages +
                "\nპირველი იუზერის ID: " + firstUserId + "\nპირველი იუზერის იმეილი: "+firstUserEmail);
    }



    @Test(priority = 6, description = "data.email JSON Path-ის გამოყენებით ყველა email შეინახეთ List ტიპის\n" +
            "ცვლადში. ციკლით გადაუარეთ სიას და გადაამოწმეთ, რომ არცერთი email არ\n" +
            "არის null ან ცარიელი.")
    public void isNullOrEmptyEmail(){
        Response response = RestAssured.get("https://reqres.in/api/users?page=1");
        List<String> userEmail = response.jsonPath().getList("data.email");

        for(int i=0; i<userEmail.size(); i++){
            Assert.assertNotNull(userEmail.get(i));
            Assert.assertNotEquals(userEmail.get(i), "");
        }
    }


    @Test(priority = 7, description = "ყველა email-ს გადაუარეთ ციკლით და SoftAssert-ის გამოყენებით\n" +
            "გადაამოწმეთ, რომ თითოეული შეიცავს @ სიმბოლოს. შეცდომის შემთხვევაში\n" +
            "შეტყობინებაში დაბეჭდეთ პრობლემური email-ის მნიშვნელობაც.")
    public void emailSymbol(){
        Response response = RestAssured.get("https://reqres.in/api/users?page=1");
        List<String> userEmail = response.jsonPath().getList("data.email");

        SoftAssert sf = new SoftAssert();

        for(int i=0; i<userEmail.size(); i++){
            sf.assertTrue(
                    userEmail.get(i).contains("@"),
                    "email არ შეიცავს @ : " + userEmail.get(i)
            );
        }
        sf.assertAll();
    }




    @Test(priority = 8, description = "მთლიანად data შეინახეთ List<Map<String, Object>> ტიპის ცვლადში.\n" +
            "ციკლით გადაუარეთ მომხმარებლებს და თითოეულზე დაბეჭდეთ: id, first_name, last_name, email")
    public void userInfo(){
        Response response = RestAssured.get("https://reqres.in/api/users?page=1");
        List<Map<String, Object>> users = response.jsonPath().getList("data");

        for(Map<String, Object> user : users){
            Object id = user.get("id");
            Object name = user.get("first_name");
            Object lastName = user.get("last_name");
            Object email = user.get("email");


            System.out.println("id: " + id + "\nfirst name: " + name + "\nlast name: " + lastName +
                    "\nemail: " + email + "\n");
        }
    }



    @Test(priority = 9, description = "პირველი Request-იდან წამოიღეთ total_pages. შემდეგ ციკლით გამოიძახეთ\n" +
            "ყველა გვერდი და თითოეული გვერდიდან წამოიღეთ ყველა მომხმარებელი.\n" +
            "გადაამოწმეთ, რომ თითოეული მომხმარებლის id > 0")
    public void pagesView(){
        Response response = RestAssured.get("https://reqres.in/api/users?page=1");
        int totalPages = response.jsonPath().getInt("total_pages");


        for(int i=1; i<totalPages; i++){
            Response pageResponse = RestAssured.get("https://reqres.in/api/users?page=" + i);
            List<Map<String, Object>> users = pageResponse.jsonPath().getList("data");

            for(Map<String, Object> user : users){
                int id = (int)user.get("id");
                String firstName = (String)user.get("first_name");
                String lastName = (String)user.get("last_name");
                String email = (String)user.get("email");


                Assert.assertTrue(
                        id>0,
                        "user-ის აიდი არის 0 ან ნაკლები: " + id
                );


                System.out.println(
                        "id: " + id +
                                "\nfirst name: " + firstName +
                                "\nlast name: " + lastName +
                                "\nemail: " + email +
                                "\n"
                );
            }
        }
    }

    @Test(priority = 10, description = "total_pages-ის მიხედვით გამოიძახეთ ყველა გვერდი და ყველა\n" +
            "მომხმარებელზე SoftAssert-ის გამოყენებით გადაამოწმეთ:\n" +
            "id > 0, email არ არის null, email არ არის ცარიელი, email შეიცავს @ სიმბოლოს" +
            "first_name არ არის null ან ცარიელი, last_name არ არის null ან ცარიელი")
    public void checkUserInfo(){
        Response response = RestAssured.get("https://reqres.in/api/users?page=1");
        int totalPages = response.jsonPath().getInt("total_pages");
        SoftAssert softAssert =new SoftAssert();

        for(int i=1; i<=totalPages; i++){
            Response pageResponse = RestAssured.get("https://reqres.in/api/users?page=" + i);
            List<Map<String, Object>> users = pageResponse.jsonPath().getList("data");


            for(Map<String, Object> user : users){
                int id = (int)user.get("id");
                String firstName = (String)user.get("first_name");
                String lastName = (String)user.get("last_name");
                String email = (String)user.get("email");


                softAssert.assertTrue(id>0, "id არ არის მეტი 0-ზე: " + id);
                softAssert.assertNotNull(email, "არის null: " + email);
                softAssert.assertTrue(!email.isEmpty(), "email არის ცარიელი");
                softAssert.assertTrue(email.contains("@"), "email არ შეიცავს @: "+email);
                softAssert.assertNotNull(firstName, "სახელი არის null: "+firstName);
                softAssert.assertNotEquals(firstName, "", "სახელი არის ცარიელი: "+firstName);
                softAssert.assertNotNull(lastName, "გვარი არის null: "+lastName);
                softAssert.assertNotEquals(lastName, "", "გვარი არის ცარიელი: "+lastName);
            }
            softAssert.assertAll();
        }
    }
}


