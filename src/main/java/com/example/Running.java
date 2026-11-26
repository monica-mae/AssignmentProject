package com.example;
import java.lang.classfile.Superclass;
import java.time.Duration;
import java.util.Scanner;

import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.Date;

public class Running extends Exercise {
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

    public void logRunningExercise(Duration duration) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the distance (in kilometers):");
        distance = scanner.nextDouble();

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

    public void outputHistory(ArrayList<String> history){
        for (int i = 0; i < history.size(); i++){
            System.out.println(i+1 + ". Date - " + history.get(i));
        }
    }

}