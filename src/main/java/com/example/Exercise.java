package com.example;
import java.time.Duration;
import java.util.Date;
import java.util.Scanner;

public class Exercise {
    // String exerciseType;
    private Date date;
    private Duration duration;
    Scanner scanner = new Scanner(System.in);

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

}
