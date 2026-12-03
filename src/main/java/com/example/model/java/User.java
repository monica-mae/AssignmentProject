package com.example.model.java;
import com.example.storage.java.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.io.IOException;


public class User {
    Main main = new Main();
    Scanner scanner = new Scanner(System.in);

    public UserAccount signUp() {
        UserAccount userAccount;
        System.out.println("Please select an option to sign in");

        HashMap<String, String> signInOptions = new HashMap<>();
        signInOptions.put("1", "Sign into existing account");
        signInOptions.put("2", "Create new account");
        String option = main.checkUserOption(signInOptions);

        if (option.equals("1")) {
            userAccount = signIn();
        } else {
            userAccount = createAccount();
        }

        return userAccount;
    }

    public UserAccount signIn(){
        String email = getUserEmail();
        System.out.println("Enter your password");
        String inputtedPassword = scanner.nextLine();
        ArrayList<String> user = new ArrayList<String>();

        UserJsonReader userJsonReader = new UserJsonReader();
        user = userJsonReader.findUser(email);
        if (user.size()==0){
            System.out.println("Account with this email has not been found, create an account");
            return signUp();
        }
        else{
            if (user.get(2).equals(inputtedPassword)) {
                UserAccount userAccount = new UserAccount(user.get(1), email, user.get(2));
                return userAccount;
            }
            else{
                System.out.println("Invalid email or password");
                return signUp();
            }
        }

    }

    public UserAccount createAccount() {
        System.out.println("Create new account selected."); 
        String name = getUserName();
        String email = getUserEmail();
        String password = getUserPassword();

        
        UserJsonWriter userJsonWriter = new UserJsonWriter();
        UserJsonReader userJsonReader = new UserJsonReader ();

        //Checks if account with this email already exists
        if (userJsonReader.findUser(email).size()==0){
            //If no account is found, then new account is created
            try{
                UserAccount userAccount = userJsonWriter.jsonWriter(name, email, password);
                System.out.println("Account created, welcome " + name);
                return userAccount;
            }
            catch(IOException e){
                System.out.println("Error adding user: " + e);
                return signUp();
            }
        }
        //If account found with matching email, sends user back to start
        else{
            System.out.println("An account with this email already exists");
            return signUp();
        }
        
    }

    //Capitalise first letters of each word in a string
    public String capitaliseFirstLetter(String s){
        String capitalisedName = "";

        String[] names = s.split(" ");
        for (String nameSlice : names){
            capitalisedName += Character.toUpperCase(nameSlice.charAt(0));
            for (int j = 1; j < nameSlice.length(); j++){
                capitalisedName += Character.toLowerCase(nameSlice.charAt(j));
            }
            capitalisedName += " ";
        }
        capitalisedName = capitalisedName.substring(0, capitalisedName.length()-1);
        return capitalisedName;
    }


    //Retrieves the name of the user
    public String getUserName(){
        String name;
        int nameAttemptsCount = 0;

        //Asks user to input their name
        do{
            if (nameAttemptsCount != 0) {
                System.out.println("Invalid name, your name must not be blank or include any numbers");
            }

            System.out.println("Please enter your name");
            name = scanner.nextLine();
            nameAttemptsCount++;
        } while(name.matches(".*\\d.*") || name.replace(" ", "").isEmpty()); //Checks if inputted name contains a number or is empty, if yes, user will be asked to input name again

        return capitaliseFirstLetter(name);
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

        return email.toLowerCase();
    }

    public boolean checkForUpperCase(String password){
        boolean upperFound = false;
        for (int i = 0; i < password.length(); i++){
            if (Character.isUpperCase(password.charAt(i))){
                upperFound = true;
            }
        }
        return upperFound;
    }

    public String getUserPassword(){
        boolean validPassword = true;

        System.out.println("Create a password");
        System.out.println("Password must be atleast 8 characters long");
        System.out.println("Password must contain atleast 1 number");
        System.out.println("Password must contain atleast 1 upper case");
        String password = scanner.nextLine(); 

        if (password.length() < 8){
            validPassword = false;
            System.out.println("Invalid password length");
        }
        else if (!password.matches(".*\\d.*")){
            validPassword = false;
            System.out.println("Password does not include a number");
        }
        else if (!checkForUpperCase(password)){
            validPassword = false;
            System.out.println("Password does not include an uppercase");
        }

        if (validPassword){
            return password;
        }
        else{
            return getUserPassword();
        }


    }
}
