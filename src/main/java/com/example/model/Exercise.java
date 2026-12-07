package com.example.model;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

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

    //Checks a user input to ensure it can be converted to a double
    //This function is a reusable function, used by Exercise and it's extended classes as many inputs require type check validation
    public boolean checkForDouble(String userInput){
        try{ //Uses a try catch statement to prevent the system from crashing if a double has not been inputted
            Double.parseDouble(userInput);
        }
        catch(Exception e){
            return false;
        }   
        return true;
    }

    //Checks a user input to ensure it can be converted to an integer
    //This function is a reusable function, used by Exercise and it's extended classes as many inputs require type check validation
    public boolean checkForInt(String userInput){
        try{ //Uses a try catch statement to prevent the system from crashing if an integer has not been inputted
            Integer.parseInt(userInput);
        }
        catch(Exception e){
            return false;
        }   
        return true;
        }

    //Asks user to input the date of the exercise 
    public LocalDate getExerciseDate() {
        
        System.out.println("Please enter the date of the exercise (YYYY/MM/DD):");

            try{ //uses a try catch statement to prevent the system from crashing if an invalid date format has been inputted
            //Trys to convert the input to a LocalDate format, using the format of yyyy/mm/dd
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            _date = LocalDate.parse(scanner.nextLine(), formatter);
            }
            catch (Exception e) {

                System.out.println("Invalid date format. Please enter the date in YYYY/MM/DD format.");
                return getExerciseDate(); //Restarts the process if an invalid date has been inputted
            }

        return _date;
    }

    //Asks user to input the duration of the exercise
    public int getExerciseDuration() {  
        boolean firstAttempt = true;
        String durationInput;

        
        //Continously asks user to input duration whilst duration is less than 1 or cannot be converted to an integer
        //Function makes use of a do-while loop to ensure code always runs atleast once to take user input
        do { 
            //If it is not the user's first attempt, an error message is displayed. This helps to improve usability and the flow of the system.
            if (!firstAttempt){
                System.out.println("That is not a valid duration, please ensure you enter a whole number between 1 and 1000");
            }
            //takes user input
            System.out.println("Please enter the duration of the exercise in minutes:");
            durationInput = scanner.nextLine();
            //Sets first attempt to false
            firstAttempt = false;
        } while(!checkForInt(durationInput) || Integer.parseInt(durationInput) < 1 || Integer.parseInt(durationInput) > 1000);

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
