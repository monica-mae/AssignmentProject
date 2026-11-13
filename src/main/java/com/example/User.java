package com.example;
import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;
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
        String name = getUserName();
        String email = getUserEmail();

        
        UserJsonWriter userJsonWriter = new UserJsonWriter();
        UserJsonReader userJsonReader = new UserJsonReader();
        if (userJsonReader.findUser(email).length()==0){
            try{
                userJsonWriter.jsonWriter(name, email);
                System.out.println("Account created, welcome " + name);
            }
            catch(IOException e){
                System.out.println("Error adding user: " + e);
            }
        }
        else{
            System.out.println("An account with this email already exists");
            signUp();
        }


        

        
    }

    //Retrieves the name of the user
    public String getUserName(){
        String name;
        int nameAttemptsCount = 0;

        //Asks user to input their name
        do{
            if (nameAttemptsCount != 0) {
                System.out.println("Invalid name, your name must not include any numbers");
            }

            System.out.println("Please enter your name");
            name = scanner.nextLine();
            nameAttemptsCount++;
        } while(name.matches(".*\\d.*")); //Checks if inputted name contains a number, if yes, user will be asked to input name again

        return name;

    }

    //Retrieves user's email address
    public String getUserEmail(){
        String email;        
        int emailAttemptsCount = 0;
        String emailPattern = "^(.+)@(\\S+)$";

        //Asks user to input their email
        do{
            if (emailAttemptsCount != 0) {
                System.out.println("That is not a valid email address");
            }

            System.out.println("Please enter your email address");
            email = scanner.nextLine();
            emailAttemptsCount++;
             // Checks if email address is valid email format, if not then user is asked to input email again
        } while(!Pattern.compile(emailPattern).matcher(email).matches());

        return email;
    }

    public boolean checkIfUserExists(){
        UserJsonReader userJsonReader = new UserJsonReader();

        return false;
    }
}
