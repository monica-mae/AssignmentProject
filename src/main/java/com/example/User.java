package com.example;
import java.util.HashMap;
import java.util.Scanner;

public class User {
    Scanner scanner = new Scanner(System.in);

    public void signUp() {
        System.out.println("Please select an option to sign in");

        HashMap<String, String> signInOptions = new HashMap<>();
        signInOptions.put("1", "Sign into existing account");
        signInOptions.put("2", "Create new account");
        String option = Main.checkUserOption(signInOptions);

        if (option.equals("1")) {
            System.out.println("Sign into existing account selected.");
            signIn();
        } else if (option.equals("2")) {
            System.out.println("Create new account selected.");
            createAccount();
        }
    }

    public void signIn(){

    }

    public void createAccount(){
        
    }
}
