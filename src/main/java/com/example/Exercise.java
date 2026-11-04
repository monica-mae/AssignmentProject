package com.example;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Scanner;

public class Exercise {
    String exerciseType;
    Date date;
    Duration duration;
    Scanner scanner = new Scanner(System.in);

    public void logExercise() {
        exerciseType = chooseExerciseType();
        date = getDate();
        duration = Duration.ofMinutes(getDuration());
       
        if (exerciseType.equals("Running")) {
            Running running = new Running();
            running.logRunningExercise(duration);
        } else if (exerciseType.equals("Swimming")) {
            System.out.println("Logging Swimming exercise...");
            // Additional code to log swimming exercise details can be added here
        }
    }

    public Date getDate() {
        
        System.out.println("Please enter the date of the exercise (YYYY/MM/DD):");

        try{
            date = new Date(scanner.nextLine());
            System.out.println(date); 
            }
        catch (Exception e) {
            System.out.println("Invalid date format. Please enter the date in YYYY/MM/DD format.");
            getDate(); // Restart the process
        }

        return date;
    }

    public int getDuration() {
        System.out.println("Please enter the duration of the exercise in minutes:");

        try {
            duration = Duration.ofMinutes(scanner.nextInt());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid number of minutes.");
            getDuration(); // Restart the process
        }

        return (int) duration.toMinutes();
    }

        //function to choose the type of exercise to log
    public String chooseExerciseType() {
        // Boolean firstAttempt = true;
        HashMap<String, String> exerciseTypes = new HashMap<>();
        exerciseTypes.put("1", "Running");
        exerciseTypes.put("2", "Swimming");

        System.out.println("What type of exercise would you like to log?");

        exerciseType = Main.checkUserOption(exerciseTypes);
        System.out.println("Exercise type selected: " + exerciseType);

        return exerciseTypes.get(exerciseType);
    }
}
