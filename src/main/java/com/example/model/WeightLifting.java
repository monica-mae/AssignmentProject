package com.example.model;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

import com.example.storage.java.ExerciseLog;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class WeightLifting extends Exercise{
    //parameters
    private String _exerciseName;
    private ArrayList<Integer> _reps = new ArrayList<Integer>();
    private int _sets;
    private double _weight;
    private UserAccount _user;
    Scanner scanner = new Scanner(System.in);

    //Constructors
    public WeightLifting(UserAccount user){
        this._user = user;
    }

    public WeightLifting(LocalDate date, Duration duration, String exerciseName, int sets, ArrayList<Integer> reps, double weight){
        setDate(date);
        setDuration(duration);
        this._exerciseName = exerciseName;
        this._sets = sets;
        this._reps = reps;
        this._weight = weight;
    }

    //getters and setters (There are currently no setters as these values are never changed)

    public String getExerciseName(){
        return this._exerciseName;
    }

    public void setExerciseName(String exerciseName){
        this._exerciseName = exerciseName;
    }

    public ArrayList<Integer> getReps(){
        return this._reps;
    }

    public void setReps(ArrayList<Integer> reps){
        this._reps = reps;
    }

    public int getSets(){
        return this._sets;
    }

    public void setSets(int sets){
        this._sets = sets;
    }

    public double getWeight(){
        return this._weight;
    }

    public void setWeight(double weight){
        this._weight = weight;
    }

    //Functions

    public ArrayList<Integer> getRepsPerSet(){
        boolean firstAttempt = true;
        //Loops through the number of sets to ask how many reps they did in each
        for (int i = 0; i < _sets; i++){
            firstAttempt = true;
            String repInput;
            System.out.println("How many reps did you do in set " + (i+1));
            do{
                //If it is not the first attempt, then an error message will show
                if (!firstAttempt){
                    System.out.println("Invalid number of reps, you must enter a positive integer between 1 and 1000");
                }

                //takes input from user
                repInput = scanner.nextLine();
                //Updates first attempt to equal false as it's no loger the users' first attempt
                firstAttempt = false;
            }while(!checkForInt(repInput) || Integer.parseInt(repInput) < 1 || Integer.parseInt(repInput) > 1000); //Continously runs whilst the inputted value is not an integer between 1 and 1000

            //Adds the inputted reps to the reps array list
            this._reps.add(Integer.parseInt(repInput));
        }
        return this._reps;
    }

    //gets weight from user, continuously asks until a valid double is entered
    public double getWeightInput(){
        String weightInput = "";
        boolean firstAttempt = true;
        do{
            //if it's not the first attempt, then error message shows
            if (!firstAttempt){
                System.out.println("Invalid weight, you must enter a positive number between 1 and 1000");
            } 

            //Asks user to input weight
            System.out.println("Enter the weight used in kg");
            //takes user input
            weightInput = scanner.nextLine();
            //Sets firstAttempt to false as user is no longer on their first attempt
            firstAttempt = false;
        }while(!checkForDouble(weightInput) || Double.parseDouble(weightInput) < 1 || Double.parseDouble(weightInput) > 1000
        || Double.isNaN(Double.parseDouble(weightInput))); //Continously runs whilst the inputted value is not a valid double, between 1 and 1000

        //Converts the inputted value to a double and sets this.weight to it
        this._weight = Double.parseDouble(weightInput);
        return this._weight;
    }

    //Gets number of sets input from user
    public Integer getSetsInput(){
        String setsInput = "";
        boolean firstAttempt = true;

        //Continuosly asks the user how many sets they did until a valid integer, between 1 and 1000 is entered
        do{
            //If it is not the user's first attempt then an error message shows
            if (!firstAttempt){
                System.out.println("Invalid number of sets, you must enter a positive integer between 1 and 1000");
            }

            System.out.println("How many sets did you do?");
            setsInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForInt(setsInput) || Integer.parseInt(setsInput) < 1 || Integer.parseInt(setsInput) > 1000
        || Double.isNaN(Double.parseDouble(setsInput))); //Continously runs whilst the inputted value is not a valid integer, higher than 0

        this._sets = Integer.parseInt(setsInput);
        return this._sets;
    }


    //Gets exercise name input from user
    public String getNameInput(){
        boolean firstAttempt = true;

        do{
            if (!firstAttempt){
                System.out.println("exercise name must not be blank");
            }

            System.out.println("Please enter the weight lifting exercise (eg, squats)");
            this._exerciseName = scanner.nextLine();
            firstAttempt = false;
        }while(this._exerciseName.replace(" ", "").isEmpty()); 

        return this._exerciseName;

    }

    //Calls necesary functions to log a weight lifting exercise
    public void logWeightLifting(){
        setExerciseType("Weight Lifting");
        retrieveInfo();

        //Gets input for exercise name, weight, sets and reps
        getNameInput();
        getWeightInput();
        getSetsInput();
        getRepsPerSet();

        ObjectNode json = logExercise();
        ExerciseLog exerciseLog = new ExerciseLog();
        exerciseLog.setJsonNode(json);
        exerciseLog.logJson();

        System.out.println("Weight lifting exercise logged");
    }


    @Override
    public ObjectNode logExercise() {
        ObjectNode jsonNode = super.logExercise();
        jsonNode.put("Name", _exerciseName);
        jsonNode.put("Weight",String.valueOf(_weight)+" kg");
        jsonNode.put("Sets",String.valueOf(_sets));
        jsonNode.put("Reps/set",String.valueOf(_reps));
        jsonNode.put("UserEmail",_user.getEmail());
        return jsonNode;
    }

    public String toString(){
        return "On " + getDate() + ", you completed " + _exerciseName + ". You did " + _sets +
                    " sets with a weight of " + _weight + " KG";
    }

}
