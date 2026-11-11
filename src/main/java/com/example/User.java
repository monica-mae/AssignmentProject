package com.example;
import java.util.HashMap;
import java.util.Scanner;
import java.io.IOException;

public class User {
    Scanner scanner = new Scanner(System.in);

    public void signUp() {
        System.out.println("Please select an option to sign in");

        HashMap<String, String> signInOptions = new HashMap<>();
        signInOptions.put("1", "Sign into existing account");
        signInOptions.put("2", "Create new account");
        String option = Main.checkUserOption(signInOptions);

        if (option.equals("1")) {
            signIn();
        } else if (option.equals("2")) {
            createAccount();
        }
    }

    public void signIn(){

    }

    public void createAccount() {
        System.out.println("Create new account selected."); 
        System.out.println("Please enter your name");
        String name = scanner.nextLine();

        System.out.println("Please enter your email address");
        String email = scanner.nextLine();

        UserJsonWriter userJsonWriter = new UserJsonWriter();
        UserJsonReader userJsonReader = new UserJsonReader();
        try{
            userJsonWriter.jsonWriter(name, email);
        }
        catch(IOException e){
            System.out.println("Error adding user: " + e);
        }
        

        
    }
}
