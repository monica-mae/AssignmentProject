package com.example.model;
import java.util.Scanner;
import java.time.Duration;
import java.time.LocalDate;

import com.example.storage.java.ExerciseLog;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class Swimming extends Exercise implements Speed{
    //Parameters
    private double poolLength;
    private double laps;
    private double speed;
    private UserAccount user;
    private Scanner scanner = new Scanner(System.in);

    //Constructors
    public Swimming(UserAccount user) {
        this.user = user;
    }

    public Swimming(LocalDate date, Duration duration, double poolLength, double laps, double speed){
        setDate(date);
        setDuration(duration);
        this.poolLength = poolLength;
        this.laps = laps;
        this.speed = speed;
    }

    //Getters and setters
    public void setPoolLength(double length){
        this.poolLength = length;
    }

    public double getPoolLength(){
        return this.poolLength;
    }

    public void setLaps(double laps){
        this.laps = laps;
    }

    public double getLaps(){
        return this.laps;
    }

    public double getSpeed(){ //Speed doesn't have a setter as it is calculated within the class
        return this.speed;
    }

    //Functions

    //Takes input of pool length from user
    public double getLengthInput(){
        String lengthInput = "";
        boolean firstAttempt = true;
        do{ //used a do-while loop so the code always runs atleast once to take a user input and continues to run until input is valid 
            //if the user has attempted to input length more than once, an error message will show
            if (!firstAttempt){ //this helps to improve system usability and flow
                System.out.println("Invalid pool length, you must enter a number between 1 and 1000");
            } 
            
            System.out.println("Enter the length of the pool (ft):");

            //takes user input
            lengthInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForDouble(lengthInput) || Double.parseDouble(lengthInput) < 1 || Double.parseDouble(lengthInput) > 1000
        || Double.isNaN(Double.parseDouble(lengthInput))); // continues to run until a valid double, between 1 and 1000 has been inputted
        return Double.parseDouble(lengthInput);
    }

    //Takes input of number of laps from user
    public double getLapsInput(){
        String lapsInput = "";
        boolean firstAttempt = true;
        do{ //used a do-while loop so the code always runs atleast once to take a user input and continues to run until input is valid 
            //if the user has attempted to input laps more than once, an error message will show
            if (!firstAttempt){ //this helps to improve system usability and flow
                System.out.println("Invalid number of laps, you must enter a number between 1 and 1000");
            } 
            
            System.out.println("How many laps did you do?");
            //takes user input
            lapsInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForDouble(lapsInput) || Double.parseDouble(lapsInput) < 1 || Double.parseDouble(lapsInput) > 1000
        || Double.isNaN(Double.parseDouble(lapsInput))); // continues to run until a valid double, that is 1 or higher has been inputted
        return Double.parseDouble(lapsInput);
    }

    //Calls necesarry functions to log a swimming exercise
    public void logSwimming(){
        setExerciseType("Swimming");
        retrieveInfo();
        logSwimmingExercise();
    }

    //Calculates the speed based on the distance and duration
    public double calculateSpeed(double distance, Duration duration){
        return distance / duration.toMinutes() * 60; 
    }


    public void logSwimmingExercise(){
        //gets user inputs of pool length and number of laps
        this.poolLength = getLengthInput();
        this.laps = getLapsInput();
        // Calculates the total distance swam
        double totalDistance = this.poolLength * this.laps;

        //Calls calculateSpeed from Speed interface to calculate the speed of the exercise
        speed = calculateSpeed(totalDistance, getDuration());

        System.out.println("Swimming exercise logged: Pool length = " + poolLength + " Number of laps: " + laps + " km, Speed = " + speed + " ft/h");

        //Creates json object of information and passes it to the ExerciseLog class to append exercise.json
        ObjectNode json = logExercise();
        ExerciseLog exerciseLog = new ExerciseLog();
        exerciseLog.setJsonNode(json);
        exerciseLog.logJson();
    }


    //Polymorphism on super class logExercise to add inputted info as Swimming extends Exercise and requires more fields to be saved
    @Override
    public ObjectNode logExercise() {
        //Calls logExercise from super class to retrieve basic json
        ObjectNode jsonNode = super.logExercise();

        //Adds inputted pool length, number of laps, calculated speed and user email to json
        jsonNode.put("pool length", String.valueOf(poolLength));
        jsonNode.put("number of laps", String.valueOf(laps));
        jsonNode.put("Speed",String.valueOf(speed)+" ft/hr");
        jsonNode.put("UserEmail",user.getEmail());
        return jsonNode;
    }

    public String toString(){

        return "On " + getDate() + ", You swam " + laps + " laps of a " + poolLength + " ft pool with a speed of " + speed + " ft/hr";
    }
}
