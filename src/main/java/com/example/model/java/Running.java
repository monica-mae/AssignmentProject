package com.example.model.java;
import java.time.Duration;
import java.util.Scanner;

import com.example.storage.java.ExerciseLog;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.Date;

public class Running extends Exercise implements Speed{
    private double distance;
    private double speed;
    private UserAccount user;

    public Running(UserAccount user){
        this.user = user;
    }

    public Running(Date date, Duration duration, double distance, double speed){
        setDate(date);
        setDuration(duration);
        this.distance = distance;
        this.speed = speed;
    }


    public double getDistance(){
        return this.distance;
    }

    public double getSpeed(){
        return this.speed;
    }


    public void logRunning(){
        setExerciseType("Running");
        retrieveInfo();
        logRunningExercise(getDuration());

    }

    //Calculates the speed based on the distance and duration
    public double calculateSpeed(double distance, Duration duration){
        return distance / duration.toMinutes() * 60; 
    }

    public double getDistanceInput(){
        String distanceInput = "";
        boolean firstAttempt = true;
        do{
            if (!firstAttempt){
                System.out.println("Invalid distance, you must enter a number");
            } 
            System.out.println("Enter the distance (in kilometers):");
            distanceInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForDouble(distanceInput));
        return Double.parseDouble(distanceInput);
    }

    public void logRunningExercise(Duration duration) {
        Scanner scanner = new Scanner(System.in);

        distance = getDistanceInput();

        speed = calculateSpeed(distance, duration);
        System.out.println("Running exercise logged: Distance = " + distance + " km, Speed = " + speed + " km/h");
        ObjectNode json = logExercise();
        ExerciseLog exerciseLog = new ExerciseLog();
        exerciseLog.setJsonNode(json);
        exerciseLog.logJson();
    }

    @Override
    public ObjectNode logExercise() {
        ObjectNode jsonNode = super.logExercise();
        jsonNode.put("Distance", String.valueOf(distance));
        jsonNode.put("Speed",String.valueOf(speed)+" km/h");
        jsonNode.put("UserEmail",user.getEmail());
        System.out.println(jsonNode);
        return jsonNode;
    }

    public String toString(){
        String[] dateArray = getDate().toString().split(" ");

        return "On " + dateArray[0] + " " + dateArray[1] + " " + dateArray[2] + ", you ran " + this.distance + " km in " + getDuration().toMinutes() +
        " minutes with a speed of " + speed + "km/h";
    }

}