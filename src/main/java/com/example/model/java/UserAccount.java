package com.example.model.java;

//Class to store information about the user account
public class UserAccount {
    //parameters
    private String _name;
    private String _email;
    private String _password;

    //Contructor
    public UserAccount(String name, String email, String password) {
        this._name = name;
        this._email = email;
        this._password = password;
    }

    //Getters and setters
    public String getName(){
        return _name;
    }

    public void setName(String name){
        this._name = name;
    }

    public String getEmail(){
        return _email;
    }

    public void setEmail(String email){
        this._email = email;
    }


    public String getPassword(){
        return _password;
    }

public void setPassword(String password){
        this._password = password;
    }



}