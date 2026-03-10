package org.example;

public class UserRepository {
    public UserRepository(){
        System.out.println("User Repository constructor ");
    }
    public String saveUser() {
        return "User data saved in database";
    }
}
