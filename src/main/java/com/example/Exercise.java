package com.example;
import java.time.Duration;
import java.util.Date;
import java.util.Scanner;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class Exercise {
    private String exerciseType;
    private Date date;
    private Duration duration;
    private ObjectNode jsonNode;

    Scanner scanner = new Scanner(System.in);


    public Date getDate(){
        return this.date;
    }

    public void setDate(Date date){
        this.date = date;
    }

    public Duration getDuration(){
        return this.duration;
    }

    public void setDuration(Duration duration){
        this.duration = duration;
    }

    public void setExerciseType(String exerciseType){
        this.exerciseType = exerciseType;
    }

    public ObjectNode getJsonNode(){
        return jsonNode;
    }


    public Date getExerciseDate() {
        
        System.out.println("Please enter the date of the exercise (YYYY/MM/DD):");

        try{
            date = new Date(scanner.nextLine());
            System.out.println(date); 
            }
        catch (Exception e) {
            System.out.println("Invalid date format. Please enter the date in YYYY/MM/DD format.");
            getExerciseDate(); // Restart the process
        }

        return date;
    }

    public int getExerciseDuration() {
        System.out.println("Please enter the duration of the exercise in minutes:");

        try {
            duration = Duration.ofMinutes(scanner.nextInt());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid number of minutes.");
            getExerciseDuration(); // Restart the process
        }
        return (int) duration.toMinutes();
    }

    public void retrieveInfo(){
        this.date = getExerciseDate();
        this.duration = Duration.ofMinutes(getExerciseDuration());
    }

    // //Reads the 
    // public void readPreviousExercise(){

    // }

    //Logs the exercise to Exercise.json
    public ObjectNode logExercise(){
        ExerciseLog exerciseLog = new ExerciseLog();

        ObjectMapper objectMapper = new ObjectMapper();
        jsonNode = objectMapper.createObjectNode();
        jsonNode.put("Date", this.date.toString());
        jsonNode.put("Exercise Type", this.exerciseType);
        jsonNode.put("Duration", duration.toString());

        return jsonNode;
    }

    public double calculateSpeed(double distance, Duration duration){
        return distance / duration.toMinutes() * 60; // Calculate speed in km/h
    }



}
