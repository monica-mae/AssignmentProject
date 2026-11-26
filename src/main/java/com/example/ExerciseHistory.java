package com.example;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.TimeZone;
import java.util.Date;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Locale;
import java.time.Month;

public class ExerciseHistory {
    private UserAccount user;
    private ArrayList<Running> runningHistory = new ArrayList<Running>();
    private ArrayList<Swimming> swimmingHistory = new ArrayList<Swimming>();
    private ArrayList<WeightLifting> weightsHistory = new ArrayList<WeightLifting>();


    public ExerciseHistory(UserAccount user){
        this.user = user;
    }

    public int monthToNum(String monthAbbreviation){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM",Locale.ENGLISH);
        Month month = Month.from(formatter.parse(monthAbbreviation));
        return month.getValue();
    }

    public Date formatDate(String dateString){
        String[] dateArray = dateString.split(" ");
        String day = dateArray[2];
        String month = dateArray[1];
        String year = dateArray[5].replace("\"", "");
        Date date = new Date(Integer.parseInt(year),monthToNum(month),Integer.parseInt(day));
        
        return date;
    }

    //Takes info and creates an instance of Running class and adds to ArrayList
    public void createRunningArray(JsonNode log, Date date, Duration duration){
        //gets speed, removes quotation marks and unit and converts to double
        String speedString = log.get("Speed").toString().replace("\"", "").split(" ")[0];
        Double speed = Double.parseDouble(speedString);
                   
        //Gets distance and formats it into a double
        String distanceString = log.get("Distance").toString().replace("\"", "");
        Double distance = Double.parseDouble(distanceString);

        //Creates object of running and adds to arraylist
        Running running = new Running(date, duration, distance, speed);
        runningHistory.add(running);
    }

    //Pool length, laps, speed
    public void createSwimmingArray(JsonNode log, Date date, Duration duration){
        //gets speed, removes quotation marks and unit and converts to double
        String speedString = log.get("Speed").toString().replace("\"", "").split(" ")[0];
        Double speed = Double.parseDouble(speedString);

        //Gets pool length, removes quotation marks and converts to double
        String lengthString = log.get("pool length").toString().replace("\"", "");
        Double poolLength = Double.parseDouble(lengthString);

        String lapsString = log.get("number of laps").toString().replace("\"", "");
        Double laps = Double.parseDouble(lapsString);

        Swimming swimming = new Swimming(date,duration,poolLength,laps,speed);
        swimmingHistory.add(swimming);
    }


    public void createWeightsArray(JsonNode log, Date date, Duration duration){
        //Retreives the exercise name from the JSON object
        String name = log.get("Name").toString().replace("\"", "");

        //Retrieves number of sets from JSON object and converts it to integer
        String setsString = log.get("Sets").toString().replace("\"", "");
        int sets = Integer.parseInt(setsString);
        
        //Retrieves the number of reps from JSON object
        String repsString = log.get("Reps/set").toString().replace("\"", "");
        //Removes the square brackets from the string
        repsString = repsString.replace("[", "").replace("]","").replace(" ","");
        //Creates an array list to store each set of reps
        ArrayList<Integer> reps = new ArrayList<>();
        //String array to store each number of reps
        String[] repsStringArray = repsString.split(",");
        //Loops through the strign array, converting each string to an integer and adding it to reps arraylist
        for (String s : repsStringArray){
            reps.add(Integer.parseInt(s));
        }

        //Gets weight from JSON object and converts it to double
        String weightString = log.get("Weight").toString().replace("\"", "").split(" ")[0];
        Double weight= Double.parseDouble(weightString);

        WeightLifting weightLifting = new WeightLifting(date,duration,name,sets,reps,weight);
        weightsHistory.add(weightLifting);

    }

    public void getUserHistory(){
        ExerciseLog exerciseLog = new ExerciseLog();
        JsonNode json;

        try{
            json = exerciseLog.jsonReader();
            // System.out.println(json);
        }
        catch (IOException e){
            System.out.println("Could not load exercise history");
            return;
        }

        for (var log : json.get("Exercise")){
            String email = log.get("UserEmail").toString().replace("\"", "");
            if (email.equals(user.getEmail())){
                //Retrieves the date from each json object and formats it into date
                Date date = formatDate(log.get("Date").toString());

                //Retrieves duration from json object and formats it 
                String d = log.get("Duration").toString().replace("\"", "");
                Duration duration = Duration.ofMinutes(Integer.parseInt(d));

                if (log.get("Exercise Type").toString().replace("\"", "").equals("Running")){
                    createRunningArray(log, date, duration);
                }

                else if (log.get("Exercise Type").toString().replace("\"", "").equals("Swimming")){
                    createSwimmingArray(log, date, duration);
                }

                else if (log.get("Exercise Type").toString().replace("\"", "").equals("Weight Lifting")){
                    createWeightsArray(log, date, duration);
                }

            }
        }

        //outputRunningHistory();
        //outputSwimmingHistory();
        outputWeightsHistory();
    }

    public void outputRunningHistory(){
        for(Running runningLog : runningHistory){
            String[] dateArray = runningLog.getDate().toString().split(" ");
            System.out.println("On " + dateArray[0] + " " + dateArray[1] + " " + dateArray[2] +
             ", you ran " + runningLog.getDistance() + " Km in " + runningLog.getDuration().toMinutes() + " minutes" +
             " with a speed of " + runningLog.getSpeed() + " Km/h");
        }     
    }

    public void outputSwimmingHistory(){
        for (Swimming swimmingLog : swimmingHistory){
            String[] dateArray = swimmingLog.getDate().toString().split(" ");
            System.out.println("On " + dateArray[0] + " " + dateArray[1] + " " + dateArray[2] + 
            ", You swam " + swimmingLog.getLaps() + " laps of a " + swimmingLog.getPoolLength() + " ft pool " +
            "in " + swimmingLog.getDuration().toMinutes() + " minutes with a speed of " + swimmingLog.getSpeed() + " ft/hr");
        }
    }

    public void outputWeightsHistory(){
        for (WeightLifting weightsLog : weightsHistory){
            String[] dateArray = weightsLog.getDate().toString().split(" ");
            System.out.println("On " + dateArray[0] + " " + dateArray[1] + " " + dateArray[2] +
                ", you completed " + weightsLog.getExerciseName() + ". You did " + weightsLog.getSets() +
                " sets"
            );
            for (int i = 0; i < weightsLog.getSets(); i++){
                System.out.println("Set " + (i+1) + " : " + weightsLog.getReps().get(i) + " reps");
            }
            System.out.println();
        }
    }

    public void selectExerciseType(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Would you like to view you history of running (1), swimming (2) or weight lifting (3)?");
        System.out.println("Enter 1, 2 or 3");
        String input = scanner.nextLine();

        if (input.equals("1")){

        }
        else if (input.equals("2")){

        }
        else if (input.equals("3")){

        }
        else{
            System.out.println("That is not a valid option");
            selectExerciseType();
        }
    }
}
