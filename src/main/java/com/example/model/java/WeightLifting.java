package com.example.model.java;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;

import com.example.storage.java.ExerciseLog;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class WeightLifting extends Exercise{
    private String exerciseName;
    private ArrayList<Integer> reps = new ArrayList<Integer>();
    private int sets;
    private double weight;
    private UserAccount user;
    Scanner scanner = new Scanner(System.in);

    public WeightLifting(UserAccount user){
        this.user = user;
    }

    public WeightLifting(Date date, Duration duration, String exerciseName, int sets, ArrayList<Integer> reps, double weight){
        setDate(date);
        setDuration(duration);
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public String getExerciseName(){
        return this.exerciseName;
    }

    public ArrayList<Integer> getReps(){
        return this.reps;
    }

    public int getSets(){
        return this.sets;
    }

    public double getWeight(){
        return this.weight;
    }

    //Checks a user input to ensure it can be converted to an integer
    public boolean checkForInt(String userInput){
        try{
            Integer.parseInt(userInput);
        }
        catch(Exception e){
            return false;
        }   
        return true;
    }

    //Checks a user input to ensure it can be converted to a doubkle
    public boolean checkForDouble(String userInput){
        try{
            Double.parseDouble(userInput);
        }
        catch(Exception e){
            return false;
        }   
        return true;
    }

    public void getRepsPerSet(){
        boolean firstAttempt = true;
        //Loops through the number of sets to ask how many reps they did in each
        for (int i = 0; i < sets; i++){
            firstAttempt = true;
            String repInput;
            System.out.println("How many reps did you do in set " + (i+1));
            do{
                if (!firstAttempt){
                    System.out.println("Invalid number of reps, you must enter an integer");
                }

                repInput = scanner.nextLine();
                firstAttempt = false;
            }while(!checkForInt(repInput));
            reps.add(Integer.parseInt(repInput));
        }

        System.out.println(reps);
    }

    //gets weight from user, continuously asks until a valid double is entered
    public void getWeightInput(){
        String weightInput = "";
        boolean firstAttempt = true;
        do{
            if (!firstAttempt){
                System.out.println("Invalid weight, you must enter a number");
            } 
            System.out.println("Enter the weight used in kg");
            weightInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForDouble(weightInput));

        this.weight = Double.parseDouble(weightInput);
    }

    public void getUserInputs(){
        String setsInput = "";
        boolean firstAttempt = true;

        do{
            if (!firstAttempt){
                System.out.println("exercise name must not be blank");
            }

            System.out.println("Please enter the weight lifting exercise (eg, squats)");
            this.exerciseName = scanner.nextLine();
            firstAttempt = false;
        }while(this.exerciseName.isEmpty());


        firstAttempt = true;
        getWeightInput();

        //Continuosly asks the user how many sets they did until a valid integer is entered
        do{
            //If it is not the user's first attempt then an error message shows
            if (!firstAttempt){
                System.out.println("Invalid number of sets, you must enter an integer");
            }

            System.out.println("How many sets did you do?");
            setsInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForInt(setsInput));

        this.sets = Integer.parseInt(setsInput);

        getRepsPerSet();
    }

    public void logWeightLifting(){
        setExerciseType("Weight Lifting");
        retrieveInfo();
        getUserInputs();
        
        ObjectNode json = logExercise();
        ExerciseLog exerciseLog = new ExerciseLog();
        exerciseLog.setJsonNode(json);
        exerciseLog.logJson();
    }


    @Override
    public ObjectNode logExercise() {
        ObjectNode jsonNode = super.logExercise();
        jsonNode.put("Name", exerciseName);
        jsonNode.put("Weight",String.valueOf(weight)+" kg");
        jsonNode.put("Sets",String.valueOf(sets));
        jsonNode.put("Reps/set",String.valueOf(reps));
        jsonNode.put("UserEmail",user.getEmail());
        System.out.println(jsonNode);
        return jsonNode;
    }

    public String toString(){
        String[] dateArray = getDate().toString().split(" ");
        return "On " + dateArray[0] + " " + dateArray[1] + " " + dateArray[2] +
                    ", you completed " + exerciseName + ". You did " + sets +
                    " sets with a weight of " + weight + " KG";
    }

}
