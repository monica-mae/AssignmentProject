package com.example.model.java;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;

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

    public WeightLifting(Date date, Duration duration, String exerciseName, int sets, ArrayList<Integer> reps, double weight){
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

    //Checks a user input to ensure it can be converted to an integer
    public boolean checkForInt(String userInput){
        try{
            Integer.parseInt(userInput);
        }
        catch(Exception e){
            return false;
        }   
        return true;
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


    public void getRepsPerSet(){
        boolean firstAttempt = true;
        //Loops through the number of sets to ask how many reps they did in each
        for (int i = 0; i < _sets; i++){
            firstAttempt = true;
            String repInput;
            System.out.println("How many reps did you do in set " + (i+1));
            do{
                //If it is not the first attempt, then an error message will show
                if (!firstAttempt){
                    System.out.println("Invalid number of reps, you must enter an integer");
                }

                //takes input from user
                repInput = scanner.nextLine();
                //Updates first attempt to equal false as it's no loger the users' first attempt
                firstAttempt = false;
            }while(!checkForInt(repInput)); //Continously runs whilst the inputted value is not an integer

            //Adds the inputted reps to the reps array list
            _reps.add(Integer.parseInt(repInput));
        }
    }

    //gets weight from user, continuously asks until a valid double is entered
    public void getWeightInput(){
        String weightInput = "";
        boolean firstAttempt = true;
        do{
            //if it's not the first attempt, then error message shows
            if (!firstAttempt){
                System.out.println("Invalid weight, you must enter a number");
            } 

            //Asks user to input weight
            System.out.println("Enter the weight used in kg");
            //takes user input
            weightInput = scanner.nextLine();
            //Sets firstAttempt to false as user is no longer on their first attempt
            firstAttempt = false;
        }while(!checkForDouble(weightInput)); //Continously runs whilst the inputted value is not a double

        //Converts the inputted value to a double and sets this.weight to it
        this._weight = Double.parseDouble(weightInput);
    }


    public void getNameInput(){
        String setsInput = "";
        boolean firstAttempt = true;

        do{
            if (!firstAttempt){
                System.out.println("exercise name must not be blank");
            }

            System.out.println("Please enter the weight lifting exercise (eg, squats)");
            this._exerciseName = scanner.nextLine();
            firstAttempt = false;
        }while(this._exerciseName.isEmpty());


        firstAttempt = true;
        getWeightInput();

        //Continuosly asks the user how many sets they did until a valid integer is entered
        do{
            //If it is not the user's first attempt then an error message shows
            if (!firstAttempt){
                System.out.println("Invalid number of sets, you must enter an integer");
            }

            System.out.println("How many sets did you do?");
            setsInput = scanner.nextLine();
            firstAttempt = false;
        }while(!checkForInt(setsInput));

        this._sets = Integer.parseInt(setsInput);

        getRepsPerSet();
    }

    public void logWeightLifting(){
        setExerciseType("Weight Lifting");
        retrieveInfo();
        getNameInput();
        
        ObjectNode json = logExercise();
        ExerciseLog exerciseLog = new ExerciseLog();
        exerciseLog.setJsonNode(json);
        exerciseLog.logJson();
    }


    @Override
    public ObjectNode logExercise() {
        ObjectNode jsonNode = super.logExercise();
        jsonNode.put("Name", _exerciseName);
        jsonNode.put("Weight",String.valueOf(_weight)+" kg");
        jsonNode.put("Sets",String.valueOf(_sets));
        jsonNode.put("Reps/set",String.valueOf(_reps));
        jsonNode.put("UserEmail",_user.getEmail());
        System.out.println(jsonNode);
        return jsonNode;
    }

    public String toString(){
        String[] dateArray = getDate().toString().split(" ");
        return "On " + dateArray[0] + " " + dateArray[1] + " " + dateArray[2] +
                    ", you completed " + _exerciseName + ". You did " + _sets +
                    " sets with a weight of " + _weight + " KG";
    }

}
