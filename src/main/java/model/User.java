package model;
import java.util.*;
public class User {
    private int userId;
    private String name;
    private String email;
    private String passwordHash;

    // Constructor (without ID-- for signup)
    public User(String name,String email,String passwordHash){
        this.name=name;
        this.email=email;
        this.passwordHash=passwordHash;
    }

    //constructor (with Id -- for fetching from DB)
    public User(int userId,String name,String email,String passwordHash){
        this.userId=userId;
        this.name=name;
        this.email=email;
        this.passwordHash=passwordHash;
    }
    public int getUserId(){
        return userId;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPasswordHash(){
        return passwordHash;
    }
}
