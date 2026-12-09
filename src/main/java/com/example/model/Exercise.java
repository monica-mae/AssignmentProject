package com.example.model;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;


//Base class that handles all data and functionality that relates to Exercise
public abstract class Exercise { 
    //Parameters
    private String _exerciseType;
    private LocalDate _date;
    private Duration _duration;
    private ObjectNode _jsonNode;

    Scanner scanner = new Scanner(System.in);

    //Constructor 
    public Exercise(){

    }

    //Getters and setters
    public LocalDate getDate(){
        return this._date;
    }

    public void setDate(LocalDate date){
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

    //Functions

    //Reusable function, used by Exercise and it's extended classes to validate inputs that are intended to be a double
    public boolean checkForDouble(String userInput){
        try{ //Uses a try catch statement to prevent the system from crashing if a double has not been inputted
            Double.parseDouble(userInput);
        }
        catch(Exception e){
            return false;
        }   
        return true;
    }

    //Reusable function, used by Exercise and it's extended classes to validate inputs that are intended to be an integer
    public boolean checkForInt(String userInput){
        try{ //Uses a try catch statement to prevent the system from crashing if an integer has not been inputted
            Integer.parseInt(userInput);
        }
        catch(Exception e){
            return false;
        }   
        return true;
        }

    //Takes user input for exercise date, validates using LocalDate and a try, catch statement and formats date in yyyy/mm/dd
    public LocalDate getExerciseDate() {
        
        System.out.println("Please enter the date of the exercise (YYYY/MM/DD):");

            try{ //uses a try catch statement to prevent the system from crashing if an invalid date format has been inputted
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd"); //Formats date to ensure consitency across all exercises
            _date = LocalDate.parse(scanner.nextLine(), formatter);
            }
            catch (Exception e) {

                System.out.println("Invalid date format. Please enter the date in YYYY/MM/DD format.");
                return getExerciseDate(); //Restarts the process if an invalid date has been inputted
            }

        return _date;
    }

    //Uses do-while loop to run atleast once and continue running until a valid duration has been inputted
    public int getExerciseDuration() {  
        boolean firstAttempt = true;
        String durationInput;

        do { 
            //If it is not the user's first attempt, an error message is displayed. This helps to improve usability and the flow of the system.
            if (!firstAttempt){
                System.out.println("That is not a valid duration, please ensure you enter a whole number between 1 and 1000");
            }
            
            System.out.println("Please enter the duration of the exercise in minutes:");
            durationInput = scanner.nextLine();
            
            firstAttempt = false;
        } while(!checkForInt(durationInput) || Integer.parseInt(durationInput) < 1 
        || Integer.parseInt(durationInput) > 1000); //Runs until input is an integer (between 1 and 1000)

        //Converts input to duration data type
        Duration duration = Duration.ofMinutes(Integer.parseInt(durationInput));

        return (int) duration.toMinutes();
    }

    //Gets date and exercise duration
    public void retrieveInfo(){
        this._date = getExerciseDate();
        this._duration = Duration.ofMinutes(getExerciseDuration());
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
