package com.example.model;
import com.example.Main;
import com.example.storage.java.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.io.IOException;


public class User {
    //Parameters
    Main main = new Main();
    Scanner scanner = new Scanner(System.in);

    //Constructor
    public User(){

    }

    //Functions

    //Asks user if they would like to sign in or create account
    public UserAccount signUp() {
        UserAccount userAccount;
        System.out.println("Please select an option to sign in");

        //Creates hashmap of user options, passes it to checkUserOption
        //Hashmap was decided as the best data storage option as it allows each option to be outputted in full but also corelate to a number, making user inputs
        //easier as the user can simply enter a "1" which can be easily associated with it's value. This removes complexity and improves efficiency.
        HashMap<String, String> signInOptions = new HashMap<>(); 
        signInOptions.put("1", "Sign into existing account");
        signInOptions.put("2", "Create new account");
        String option = main.checkUserOption(signInOptions, scanner);
        System.out.println(option);

        //Selection on user option, if 1 is selected then signIn is called
        if (option.equals("1")) {
            userAccount = signIn();
        //if 1 is not selected then createAccount is called
        } else {
            System.out.println(option);
            userAccount = createAccount();
        }

        return userAccount;
    }

    //Function to allow user to sign into existing account
    public UserAccount signIn(){
        //Retrieves input for user email
        String email = getUserEmail();

        //Takes input for user's password
        System.out.println("Enter your password");
        String inputtedPassword = scanner.nextLine();

        //Creates an empty array list to store user info in
        ArrayList<String> user = new ArrayList<String>(); //array list was decided over String[] as user could return empty if the user is not found
        //Creates an object of userJsonReader
        UserJsonReader userJsonReader = new UserJsonReader();
        //Calls findUser in userJsonReader, passing in the inputted email, this searches for a user account that matches this email
        user = userJsonReader.findUser(email);
        //If no user is found, then an error message shows and user is sent back to sign up
        if (user.size()==0){
            System.out.println("Account with this email has not been found, create an account");
            return signUp();
        }
        //If a user has been found, the retrieved password is compared against the inputted password
        else{
            //If the passwords are equal, then a new userAccount is created and returned with the relevant data
            if (user.get(2).equals(inputtedPassword)) {
                UserAccount userAccount = new UserAccount(user.get(1), email, user.get(2));
                return userAccount;
            }
            //If the passwords are not equal, then an error message shows and the user is sent back to sign up
            else{
                System.out.println("Invalid email or password");
                return signUp();
            }
        }

    }

    //Function to create a new account
    public UserAccount createAccount() {
        System.out.println("Create new account selected."); 

        //Retrieves name input from user
        String name = getUserName();
        //Retrieves email input from user
        String email = getUserEmail();
        //Retreives password input from user
        String password = getUserPassword();

        //Creates an onject of userJsonWriter and UserJsonReader
        UserJsonWriter userJsonWriter = new UserJsonWriter(); //Used to add new users into User.json
        UserJsonReader userJsonReader = new UserJsonReader (); //Used to read users from User.json

        //Checks if account with this email already exists
        if (userJsonReader.findUser(email).size()==0){
            //If no account is found, then new account is created
            try{ //Used try catch statement to prevent IOException from crashing system
                UserAccount userAccount = userJsonWriter.jsonWriter(name, email, password);
                System.out.println("Account created, welcome " + name);
                return userAccount;
            }
            catch(IOException e){
                System.out.println("Error adding user: " + e);
                return signUp();
            }
        }
        //If account found with matching email, sends user back to sign up
        else{
            System.out.println("An account with this email already exists");
            return signUp();
        }
        
    }

    //Capitalise first letters of each name  eg: jane doe -> Jane Doe / jAne dOe -> Jane Doe
    public String capitaliseName(String s){
        //String used to store the capitalised name
        String capitalisedName = "";

        //Splits the name by spaces to get first name, middle name, last name, etc
        String[] names = s.split(" "); //String[] used instead of ArrayList as the length is determined instantly based on inputted string

        //Loops through each name within the names array
        for (String nameSlice : names){ //Used foreach loop over for loop as it can directly access each element within names without needing an index
            //converts the first letter to a captial and adds it to capitalised name
            capitalisedName += Character.toUpperCase(nameSlice.charAt(0));

            //Loops through each letter in the rest of that name, converts it to lowercase and adds it to capitalised name
            for (int j = 1; j < nameSlice.length(); j++){  //Used nested for loop as index was needed to specificy character
                capitalisedName += Character.toLowerCase(nameSlice.charAt(j));
            }
            //Adds a space at the end of each name
            capitalisedName += " ";
        }
        //Removes the final space from capitalised name
        capitalisedName = capitalisedName.substring(0, capitalisedName.length()-1);
        return capitalisedName;
    }


    //Retrieves the name of the user + validates it to ensure a blank string or number cannot be inputted
    public String getUserName(){
        String name;
        int nameAttemptsCount = 0;

        //Asks user to input their name
        do{ //Do-while loop used to ensure code runs atleast once and continues to run until a valid name has been inputted
            if (nameAttemptsCount != 0) {
                System.out.println("Invalid name, your name must not be blank or include any numbers");
            }

            System.out.println("Please enter your name");
            name = scanner.nextLine();
            nameAttemptsCount++;
            //Checks if inputted name contains a number or is empty, if yes, user will be asked to input name again
        } while(name.matches(".*\\d.*") || name.replace(" ", "").isEmpty()); //Removes any spaces before checking if empty to ensure user cannot enter just spaces

        return capitaliseName(name);
    }

    //Retrieves user's email address + validates it to ensure the email is in a valid email format
    public String getUserEmail(){
        String email;        
        int emailAttemptsCount = 0;
        String emailPattern = "^(.+)@(\\S+)$"; //email pattern regex to efficiently check for valid email format

        //Asks user to input their email
        do{ //Used do-while loop to ensure code runs atleast once and continues to run until a valid email has been inputted
            if (emailAttemptsCount != 0) { //Shows error message if the user has already had an attempt to improve system usability and flow
                System.out.println("That is not a valid email address");
            }

            System.out.println("Please enter your email address");
            email = scanner.nextLine();
            emailAttemptsCount++;
             // Checks if email address is valid email format, if not then user is asked to input email again
        } while(!Pattern.compile(emailPattern).matcher(email).matches());

        return email.toLowerCase(); //Sets email to lowercase to ensure consistency across all users and improve usability when signing in again
    }

    //Checks if there is an uppercase letter in the password
    public boolean checkForUpperCase(String password){
        boolean upperFound = false;
        //Loops through each letter
        for (int i = 0; i < password.length(); i++){ //Used for loop to iterate each character in password, using index to access character
            //Checks if the letter is uppercase
            if (Character.isUpperCase(password.charAt(i))){
                //If yes, upperFound is updated to true
                upperFound = true;
            }
        }
        //Returns final boolean
        return upperFound;
    }

    //Retrieves input for password from user
    public String getUserPassword(){
        boolean validPassword = true;

        //outputs all password requirements, password requirements are enforced to improve security
        System.out.println("Create a password");
        System.out.println("Password must be atleast 8 characters long");
        System.out.println("Password must contain atleast 1 number");
        System.out.println("Password must contain atleast 1 upper case");
        //Takes password input
        String password = scanner.nextLine(); 

        //Checks if the password length is less that 8
        if (password.length() < 8){
            //if yes, then valid password is set to false and error message is displayed
            validPassword = false;
            System.out.println("Invalid password length");
        }
        //Checks is the password doesn't contain a number
        else if (!password.matches(".*\\d.*")){
            //If no number is found, then valid password is set to false and error message is displayed
            validPassword = false;
            System.out.println("Password does not include a number");
        }
        //Checks if the password doesn't contain an uppercase
        else if (!checkForUpperCase(password)){
            //If there is no uppercase found, then valid password is set to false and error message is displayed
            validPassword = false;
            System.out.println("Password does not include an uppercase");
        }

        //If the password is valid, then it is returned
        if (validPassword){
            return password;
        }
        //If the password is not valid, then the function recursively calls itself so the user can input their password agains
        else{
            return getUserPassword();
        }


    }
}
