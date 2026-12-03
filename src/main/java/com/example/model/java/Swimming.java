package com.example.model.java;
import java.util.Scanner;
import java.util.Date;
import java.time.Duration;

import com.example.storage.java.ExerciseLog;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class Swimming extends Exercise implements Speed{
    private double poolLength;
    private double laps;
    private double speed;
    private UserAccount user;
    private Scanner scanner = new Scanner(System.in);

    public Swimming(UserAccount user) {
        this.user = user;
    }

    public Swimming(Date date, Duration duration, double poolLength, double laps, double speed){
        setDate(date);
        setDuration(duration);
        this.poolLength = poolLength;
        this.laps = laps;
        this.speed = speed;
    }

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

    public double getSpeed(){
        return this.speed;
    }

    public double getLengthInput(){
        System.out.println("What is the length of the pool? (ft)");
        String lengthInput = scanner.nextLine();

        try{
            this.poolLength = Double.parseDouble(lengthInput);
        }
        catch(Exception e){
            System.out.println("That is not a valid pool length, please try again");
            this.poolLength = getLengthInput();
        }

        return this.poolLength;
    }

    public double getLapsInput(){
        System.out.println("How many laps did you do?");
        String lapsInput = scanner.nextLine();

        try{
            this.laps =  Double.parseDouble(lapsInput);
        }
        catch(Exception e){
            System.out.println("That is not a valid number of laps, please try again");
            this.laps = getLapsInput();
        }
        return this.laps;
    }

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
        getLengthInput();
        getLapsInput();
        double totalDistance = this.poolLength * this.laps;
        speed = calculateSpeed(totalDistance, getDuration());
        ObjectNode json = logExercise();
        ExerciseLog exerciseLog = new ExerciseLog();
        exerciseLog.setJsonNode(json);
        exerciseLog.logJson();
    }


    @Override
    public ObjectNode logExercise() {
        ObjectNode jsonNode = super.logExercise();
        jsonNode.put("pool length", String.valueOf(poolLength));
        jsonNode.put("number of laps", String.valueOf(laps));
        jsonNode.put("Speed",String.valueOf(speed)+" ft/hr");
        jsonNode.put("UserEmail",user.getEmail());
        System.out.println(jsonNode);
        return jsonNode;
    }

    public String toString(){
        String[] dateArray = getDate().toString().split(" ");
        return "On " + dateArray[0] + " " + dateArray[1] + " " + dateArray[2] + 
                ", You swam " + laps + " laps of a " + poolLength + " ft pool " + speed + " ft/hr";
    }
}
