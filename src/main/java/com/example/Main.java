package com.example;

import java.util.HashMap;
import java.util.Scanner;

import com.example.model.ExerciseHistory;
import com.example.model.Running;
import com.example.model.Swimming;
import com.example.model.UserAccount;
import com.example.model.WeightLifting;
import com.example.model.User;

public class Main{

    public static void main(String[] args) {
        Main main = new Main();
        
        //Runs sign up function from user and assigns the returned user to currentUser
        User user = new User();
        UserAccount currentUser = user.signUp();


        
        //UserAccount currentUser = new UserAccount("sarah","sarah@example.com","password");

        //Asks user if they would like to log a new exercise or view their exercise history
        System.out.println("What would you like to do?");
        Scanner scanner = new Scanner(System.in);
        String userOption = main.checkUserOption(new HashMap<String, String>() {
            {
                put("1", "Log new exercise");
                put("2" , "View exercise history");
            }
        },scanner);

        int option = Integer.parseInt(userOption);

        //Selection on the option inputted using a switch case
        switch (option) {
            //If the first option is inputted, user is asked to choose an exercise type
            case 1:
                System.out.println("Option 1 selected.");
                String exerciseType = main.chooseExerciseType();
                //For each option, if it is selected, an instance of each object is created and the logging function is called
                if (exerciseType.equals("Running")) {
                    Running running = new Running(currentUser);
                    running.logRunning();
                }
                else if (exerciseType.equals("Swimming")){
                    Swimming swimming = new Swimming(currentUser);
                    swimming.logSwimming();
                }
                else if (exerciseType.equals("Weight lifting")){
                    WeightLifting weightLifting = new WeightLifting(currentUser);
                    weightLifting.logWeightLifting();
                }

                break;
            //If second option is inputted, instance of class ExerciseHistory is created and getUserHistory is calleds
            case 2:
                System.out.println("Option 2 selected.");
                ExerciseHistory exerciseHistory = new ExerciseHistory(currentUser);
                exerciseHistory.getUserHistory();
                break;
            default:
                System.out.println("That is not a valid option");
        }
    }

    //function to choose the type of exercise to log
    public String chooseExerciseType() {
        HashMap<String, String> exerciseTypes = new HashMap<>();
        exerciseTypes.put("1", "Running");
        exerciseTypes.put("2", "Swimming");
        exerciseTypes.put("3", "Weight lifting");

        System.out.println("What type of exercise would you like to log?");

        Scanner scanner = new Scanner(System.in);
        String exerciseType = this.checkUserOption(exerciseTypes,scanner);
        System.out.println("Exercise type selected: " + exerciseType);

        return exerciseTypes.get(exerciseType);
    }

    // reusable function to check for user option 
    public String checkUserOption(HashMap<String, String> options, Scanner scanner) //-> Takes scanner in parameter to ensure unit tests works smoothly
    {
        Boolean firstAttempt = true;
        String option;


        //Loops through options in hashmap and takes user input + validates it
        do {
            //If it is the first attempt, the error message will not show
            if (!firstAttempt) {
                System.out.println("Invalid input. Please enter a valid option.");
            }

            //Outputs all options
            for (String key : options.keySet()) {
                System.out.println(key + ") " + options.get(key));
            }
            //Takes input from user
            option = scanner.nextLine();
            //Sets firstAttempt to false, so the next time the code block runs, an error message shows
            firstAttempt = false;

        }
        while(!options.containsKey(option)); //If user enters a value that is not found in the hashMap, then the code will run again

        return option;
    }

}