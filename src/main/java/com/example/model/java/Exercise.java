package com.example.model.java;
import java.time.Duration;
import java.util.Date;
import java.util.Scanner;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public abstract class Exercise {
    //Parameters
    private String _exerciseType;
    private Date _date;
    private Duration _duration;
    private ObjectNode _jsonNode;

    Scanner scanner = new Scanner(System.in);

    //Constructor 
    public Exercise(){
        
    }

    //Getters and setters
    public Date getDate(){
        return this._date;
    }

    public void setDate(Date date){
        this._date = date;
    }

    public Duration getDuration(){
        return this._duration;
    }

    public void setDuration(Duration duration){
        this._duration = duration;
    }

    public void setExerciseType(String exerciseType){
        this._exerciseType = exerciseType;
    }

    public ObjectNode getJsonNode(){
        return _jsonNode;
    }

    //Asks user to input the date of the exercise 
    public Date getExerciseDate() {
        
        System.out.println("Please enter the date of the exercise (YYYY/MM/DD):");

        try{
            _date = new Date(scanner.nextLine());
            System.out.println(_date); 
            }
        catch (Exception e) {
            System.out.println("Invalid date format. Please enter the date in YYYY/MM/DD format.");
            getExerciseDate(); //Restarts the process if an invalid date has been inputted
        }

        return _date;
    }

    //Asks user to input the duration of the exercise
    public int getExerciseDuration() {
        System.out.println("Please enter the duration of the exercise in minutes:");

        try {
            int minutes = Integer.parseInt(scanner.nextLine());
            _duration = Duration.ofMinutes(minutes);
        } catch (Exception e) { 
            System.out.println("Invalid input. Please enter a valid number of minutes.");
            getExerciseDuration(); //Restarts the process if an invalid number of minutes has been inputted
        }
        return (int) _duration.toMinutes();
    }

    //Gets date and exercise duration
    public void retrieveInfo(){
        this._date = getExerciseDate();
        this._duration = Duration.ofMinutes(getExerciseDuration());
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

    //Creates a JSON node of the inputted exercise to be logged into Exercise.json
    public ObjectNode logExercise(){
        ObjectMapper objectMapper = new ObjectMapper();
        _jsonNode = objectMapper.createObjectNode();
        _jsonNode.put("Date", this._date.toString());
        _jsonNode.put("Exercise Type", this._exerciseType);
        _jsonNode.put("Duration", String.valueOf(_duration.toMinutes()));

        return _jsonNode;
    }

}
