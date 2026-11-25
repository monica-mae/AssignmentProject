package com.example;
import java.lang.classfile.Superclass;
import java.time.Duration;
import java.util.Scanner;

import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.Date;

public class Running extends Exercise {
    private double distance;
    private double speed;
    private UserAccount user;

    public Running(UserAccount user){
        this.user = user;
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
        jsonNode.put("distance", String.valueOf(distance));
        jsonNode.put("Speed",String.valueOf(speed)+" km/h");
        jsonNode.put("UserEmail",user.getEmail());
        System.out.println(jsonNode);
        return jsonNode;
    }

}