package model;


import org.junit.Test;

import com.example.model.Exercise;

import static org.junit.Assert.assertEquals;

import java.io.ByteArrayInputStream;
import java.util.Date;

public class ExerciseTest {
//    @Test 
//    public void testGetExerciseDate(){
//         //Sets user input to 2026/12/11
//         String data = "2026/12/11";
//         System.setIn(new ByteArrayInputStream(data.getBytes()));

//         Exercise exercise = new Exercise() {};
//         Date result = exercise.getExerciseDate();
//         Date expected = new Date("2026/12/11");

//         //Checks thats when 2026/12/11 is inputted, the date value is returned" is returned
//         assertEquals(expected, result);
//    }

   @Test 
   public void testGetExerciseDuration(){
        //Sets user input to 30
        String data = "30";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Exercise exercise = new Exercise() {};
        int result = exercise.getExerciseDuration();
    
        //Checks thats when 30 is inputted, the integer of 30 is returned
        assertEquals(30, result);
   }

   //Boundary test to ensure 1 is accepted by getExerciseDuration
   @Test 
   public void boundaryGetExerciseDuration(){
        //Sets user input to 1
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Exercise exercise = new Exercise() {};
        int result = exercise.getExerciseDuration();
    
        //Checks thats when 1 is inputted, an integer of 1 is returned
        assertEquals(1, result);
   }

     @Test 
    public void normalCheckForDouble(){
        Exercise exercise = new Exercise() {};
        boolean test = exercise.checkForDouble("3.5");
        assertEquals(true, test);
    }

    @Test 
    public void erroneousCheckForDouble(){
        Exercise exercise = new Exercise() {};
        boolean test = exercise.checkForDouble("a");
        assertEquals(false, test);
    }

   

}
