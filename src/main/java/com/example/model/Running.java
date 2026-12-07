package com.example.model;
import java.time.Duration;
import java.time.LocalDate;

import com.example.storage.java.ExerciseLog;
import com.fasterxml.jackson.databind.node.ObjectNode;


public class Running extends Exercise implements Speed{
    //parameters
    private double distance;
    private double speed;
    private UserAccount user;

    //Constructors
    public Running(UserAccount user){
        this.user = user;
    }

    public Running(LocalDate date, Duration duration, double distance, double speed){
        setDate(date);
        setDuration(duration);
        this.distance = distance;
        this.speed = speed;
    }


    //Getters and setters
    public double getDistance(){
        return this.distance;
    }

    public void setDistance(double distance){
        this.distance = distance;
    }

     
    public double getSpeed(){ //Speed doesn't have a setter as it is calculated within the class
        return this.speed;
    }

    //Functions

    //Calls all functions needed to log a running exercise
    public void logRunning(){
        setExerciseType("Running");
        retrieveInfo();
        logRunningExercise(getDuration());

    }

    //Calculates the speed based on the distance and duration
    public double calculateSpeed(double distance, Duration duration){
        return distance / duration.toMinutes() * 60; 
    }

    //Takes input from user for distance of their run
    public double getDistanceInput(){
        String distanceInput = "";
        boolean firstAttempt = true;
        //used do-while loop so the code block always runs atleast 1 to take user input and continuously runs until a valid value is inputted
        do{
            //if the user has attempted to input distance more than once, an error message will show
            //This helps to improve system usability and flow
            if (!firstAttempt){
                System.out.println("Invalid distance, you must enter a number between 1 and 1000");
            } 
            
            System.out.println("Enter the distance (in kilometers):");
            //takes user input
            distanceInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForDouble(distanceInput) || Double.parseDouble(distanceInput) < 1 || Double.parseDouble(distanceInput) > 1000
         || Double.isNaN(Double.parseDouble(distanceInput))); // continues to run until a valid double has been inputted (between 1 and 1000)
        return Double.parseDouble(distanceInput);
    }

    //Gets necesary user inputs and passes the info to ExerciseLog class to be logged
    public void logRunningExercise(Duration duration) {
        //takes user inputs
        distance = getDistanceInput();
        speed = calculateSpeed(distance, duration);

        //Creates Json object to be logged
        ObjectNode json = logExercise();
        ExerciseLog exerciseLog = new ExerciseLog();
        exerciseLog.setJsonNode(json);
        exerciseLog.logJson();

        //outputs exercise
        System.out.println("Running exercise logged: Distance = " + distance + " km, Speed = " + speed + " km/h");
    }

    //Polymorphism on logExercise to add inputted information as Running extends exercise and requires more fields to be saved
    @Override
    public ObjectNode logExercise() {
        //Calls logExercise from super class to retrieve basic json
        ObjectNode jsonNode = super.logExercise();
        //Adds inputted distance, calculated speed and user email to json
        jsonNode.put("Distance", String.valueOf(distance));
        jsonNode.put("Speed",String.valueOf(speed)+" km/h");
        jsonNode.put("UserEmail",user.getEmail());
        return jsonNode;
    }

    //Outputs info about a running object
    public String toString(){
        return "On " + getDate() + ", you ran " + this.distance + " km in " + getDuration().toMinutes() +
        " minutes with a speed of " + speed + "km/h";
    }

}