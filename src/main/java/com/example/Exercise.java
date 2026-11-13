package com.example;
import java.time.Duration;
import java.util.Date;
import java.util.Scanner;

public class Exercise {
    String exerciseType;
    Date date;
    Duration duration;
    Scanner scanner = new Scanner(System.in);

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

}
