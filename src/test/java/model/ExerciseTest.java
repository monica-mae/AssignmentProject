package model;


import org.junit.Test;

import com.example.model.java.Exercise;

import static org.junit.Assert.assertEquals;

import java.io.ByteArrayInputStream;
import java.util.Date;

public class ExerciseTest {
   @Test 
   public void testGetExerciseDate(){
        //Sets user input to 2026/12/11
        String data = "2026/12/11";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Exercise exercise = new Exercise() {};
        Date result = exercise.getExerciseDate();
        Date expected = new Date("2026/12/11");

        //Checks thats when 2026/12/11 is inputted, the date value is returned" is returned
        assertEquals(expected, result);
   }

   @Test 
   public void testgetExerciseDuration(){
        //Sets user input to 30
        String data = "30";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Exercise exercise = new Exercise() {};
        int result = exercise.getExerciseDuration();
    
        //Checks thats when 2026/12/11 is inputted, the date value is returned" is returned
        assertEquals(30, result);
   }

   

}
