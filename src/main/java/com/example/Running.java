package com.example;
import java.time.Duration;
import java.util.Scanner;
import java.util.Date;

public class Running extends Exercise {
    // Additional attributes and methods specific to running can be added here
    private double distance;
    private double speed;

    public void getData(){
        Date inputtedDate = getExerciseDate();
        this.setDate(inputtedDate);

        Duration inputtedDuration = Duration.ofMinutes(getExerciseDuration());
        this.setDuration(inputtedDuration);
        logRunningExercise(this.getDuration());
    }

    public double calculateSpeed(double distance, Duration duration){
        return distance / duration.toMinutes() * 60; // Calculate speed in km/h
    }

    public void logRunningExercise(Duration duration) {
        // Exercise exercise = new Exercise();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the distance (in kilometers):");
        distance = scanner.nextDouble();

        speed = calculateSpeed(distance, duration);
        System.out.println("Running exercise logged: Distance = " + distance + " km, Speed = " + speed + " km/h");


        // Additional code to log running exercise details can be added here
        // System.out.println("Running exercise logged: Distance = " + distance + " km, Speed = " + speed + " km/h");
    }
}