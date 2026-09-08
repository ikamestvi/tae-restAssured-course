package Models;

public class userModel {
    private int id;
    private String email;
    private String first_name;
    private String last_name;


    public userModel(){}


    public int getId(){
        return id;
    }

    public String getEmail(){
        return email;
    }

    public String getFirst_name(){
        return  first_name;
    }

    public String getLast_name(){
        return last_name;
    }
}
