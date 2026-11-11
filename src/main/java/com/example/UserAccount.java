package com.example;

public class UserAccount {
    String name;
    String email;

    public UserAccount(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }
}