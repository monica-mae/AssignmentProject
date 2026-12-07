package com.example.model;

import java.time.Duration;

//calculateSpeed function used in various classes to calculate the speed of an exercise
public interface Speed { 
    //Used by running and swimming as they both take a distance, weight lifting does not use calculateSpeed as it is not a distance-based sport
    public double calculateSpeed(double distance, Duration duration);
}
