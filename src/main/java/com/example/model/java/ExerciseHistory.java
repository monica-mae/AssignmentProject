package com.example.model.java;

import java.io.IOException;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;

import com.example.storage.java.ExerciseLog;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Locale;
import java.time.Month;

public class ExerciseHistory {
    //parameters
    private UserAccount _user;
    private ArrayList<Running> runningHistory = new ArrayList<Running>();
    private ArrayList<Swimming> swimmingHistory = new ArrayList<Swimming>();
    private ArrayList<WeightLifting> weightsHistory = new ArrayList<WeightLifting>();

    //Constructor
    public ExerciseHistory(UserAccount user){
        this._user = user;
    }

    //Getters and setters
    public UserAccount getUser(){
        return _user;
    }

    public ArrayList<Running> getRunningList(){
        return this.runningHistory;
    }

    public void setRunningList(ArrayList<Running> runningList){
        this.runningHistory = runningList;
    }

    public ArrayList<Swimming> getSwimmingList(){
        return this.swimmingHistory;
    }

    public void setSwimmingList(ArrayList<Swimming> swimmingList){
        this.swimmingHistory = swimmingList;
    }

    public ArrayList<WeightLifting> getWeightsList(){
        return this.weightsHistory;
    }

    public void setWeightsList(ArrayList<WeightLifting> weightsList){
        this.weightsHistory = weightsList;
    }



    //Functions

    //Convets a month abbreviation to it's number eg. Nov -> 11
    public int monthToNum(String monthAbbreviation){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM",Locale.ENGLISH);
        Month month = Month.from(formatter.parse(monthAbbreviation));
        return month.getValue();
    }

    //Formats date into Date data type
    public Date formatDate(String dateString){

        //Splits the date string at each space and stores each value into dateArray
        String[] dateArray = dateString.split(" ");

        //Retrieves the day, month and year from the date array
        String day = dateArray[2];
        String month = dateArray[1];
        String year = dateArray[5];

        //Creates a new date string, formatting the date correctly
        String dateString2 = year + "/" + month + "/" + day;
        //Converts the date string to a Date type
        Date date = new Date(dateString2);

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

    //takes info and creates an instance of Swimming and adds to ArrayList
    public void createSwimmingArray(JsonNode log, Date date, Duration duration){
        //gets speed, removes quotation marks and unit and converts to double
        String speedString = log.get("Speed").toString().replace("\"", "").split(" ")[0];
        Double speed = Double.parseDouble(speedString);

        //Gets pool length, removes quotation marks and converts to double
        String lengthString = log.get("pool length").toString().replace("\"", "");
        Double poolLength = Double.parseDouble(lengthString);

        //gets number of laps, removes quotation marks and converts to double
        String lapsString = log.get("number of laps").toString().replace("\"", "");
        Double laps = Double.parseDouble(lapsString);

        //Creates object of swimming and adds to array list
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

    //Retrieves user exercise history
    public void getUserHistory(){
        ExerciseLog exerciseLog = new ExerciseLog();
        JsonNode json;

        //Retrieves info from Exercise.json
        try{
            json = exerciseLog.jsonReader();
        }
        catch (IOException e){
            System.out.println("Could not load exercise history");
            return;
        }

        //loops through returned json info and checks if it belongs to the current user
        for (var log : json.get("Exercise")){
            String email = log.get("UserEmail").toString().replace("\"", "");
            if (email.equals(_user.getEmail())){
                //Retrieves the date from each json object and formats it into date
                Date date = formatDate(log.get("Date").toString().replace("\"", ""));

                //Retrieves duration from json object and formats it 
                String d = log.get("Duration").toString().replace("\"", "");
                Duration duration = Duration.ofMinutes(Integer.parseInt(d));

                //If it is a running exercise, it is added to the running array
                if (log.get("Exercise Type").toString().replace("\"", "").equals("Running")){
                    createRunningArray(log, date, duration);
                }

                //if it is a swimming exercise, it is added to the swimming array
                else if (log.get("Exercise Type").toString().replace("\"", "").equals("Swimming")){
                    createSwimmingArray(log, date, duration);
                }

                //If it is a weight lifting exercise, it is added to the weights array
                else if (log.get("Exercise Type").toString().replace("\"", "").equals("Weight Lifting")){
                    createWeightsArray(log, date, duration);
                }

            }
        }  
        selectExerciseType();
    }

    //Loops through the running array and outputs information about each run
    public void outputRunningHistory(){
        //If the user has not logged any running exercises previously then a message will be displayed to let the user know
        if (runningHistory.size() == 0) {
            System.out.println("You do not have any history of running");
        }
        else{
            for(Running runningLog : runningHistory){
                System.out.println(runningLog);
            }     
        }
    }

    //Loops through the swimming array and outputs information about each swim
    public void outputSwimmingHistory(){
        //If the user has not logged any swimming exercises previously then a message will be displayed to let the user know
        if (swimmingHistory.size()==0){
            System.out.println("You do not have any history of swimming");
        }
        else{
            for (Swimming swimmingLog : swimmingHistory){
                System.out.println(swimmingLog);
            }
        }
    }

    //Loops through the weights array and outputs information about each weight lifting exercise
    public void outputWeightsHistory(){
        //If the user has not logged any weight lifting exercises previously then a message will be displayed to let the user know
        if (weightsHistory.size()==0){
            System.out.println("You do not have any history of weight lifting");
        }
        else {
            for (WeightLifting weightsLog : weightsHistory){
                System.out.println(weightsLog);
                for (int i = 0; i < weightsLog.getSets(); i++){
                    System.out.println("Set " + (i+1) + " - " + weightsLog.getReps().get(i) + " reps");
                }
                System.out.println();
            }
        }
    }

    //Allows user tot decide which exercise type they would like to view their history for
    public void selectExerciseType(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Would you like to view you history of running (1), swimming (2) or weight lifting (3)?");
        System.out.println("Enter 1, 2 or 3");
        String input = scanner.nextLine();

        if (input.equals("1")){
            outputRunningHistory();
        }
        else if (input.equals("2")){
             outputSwimmingHistory();
        }
        else if (input.equals("3")){
            outputWeightsHistory();
        }
        else{
            System.out.println("That is not a valid option");
            selectExerciseType();
        }
    }
}
