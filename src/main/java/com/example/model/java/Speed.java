package com.example.model.java;

import java.time.Duration;

//calculateSpeed function used in various classes to calculate the speed of an exercise
public interface Speed {
    public double calculateSpeed(double distance, Duration duration);
}
