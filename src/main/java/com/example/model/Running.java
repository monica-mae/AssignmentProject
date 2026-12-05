package com.example.model;
import java.time.Duration;

import com.example.storage.java.ExerciseLog;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.Date;

public class Running extends Exercise implements Speed,CheckForDouble{
    //parameters
    private double distance;
    private double speed;
    private UserAccount user;

    //Constructors
    public Running(UserAccount user){
        this.user = user;
    }

    public Running(Date date, Duration duration, double distance, double speed){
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

    //Checks a user input to ensure it can be converted to a double
    public boolean checkForDouble(String userInput){
        try{
            Double.parseDouble(userInput);
        }
        catch(Exception e){
            return false;
        }   
        return true;
    }

    //Calculates the speed based on the distance and duration
    public double calculateSpeed(double distance, Duration duration){
        return distance / duration.toMinutes() * 60; 
    }

    //Takes input from user for distance of their run
    public double getDistanceInput(){
        String distanceInput = "";
        boolean firstAttempt = true;
        do{
            //if the user has attempted to input distance more than once, an error message will show
            if (!firstAttempt){
                System.out.println("Invalid distance, you must enter a number that is 1 or higher");
            } 
            
            System.out.println("Enter the distance (in kilometers):");
            //takes user input
            distanceInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForDouble(distanceInput) || Double.parseDouble(distanceInput) < 1); // continues to run until a valid double has been inputted
        return Double.parseDouble(distanceInput);
    }

    //Gets necesary user inputs, outputs the running exercise and passes the info to ExerciseLog class to be logged
    public void logRunningExercise(Duration duration) {
        distance = getDistanceInput();
        speed = calculateSpeed(distance, duration);
        System.out.println("Running exercise logged: Distance = " + distance + " km, Speed = " + speed + " km/h");
        ObjectNode json = logExercise();
        ExerciseLog exerciseLog = new ExerciseLog();
        exerciseLog.setJsonNode(json);
        exerciseLog.logJson();
    }

    //Polymorphism on logExercise to add inputted information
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
        String[] dateArray = getDate().toString().split(" ");

        return "On " + dateArray[0] + " " + dateArray[1] + " " + dateArray[2] + ", you ran " + this.distance + " km in " + getDuration().toMinutes() +
        " minutes with a speed of " + speed + "km/h";
    }

}