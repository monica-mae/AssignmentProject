package model;

import org.junit.Test;
import com.example.model.Exercise;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.junit.Assert.assertEquals;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ExerciseTest {
    //Tests exercise.getExerciseDate to ensure it correctly returns the expected date
   @Test 
   public void testGetExerciseDate(){
        //Sets user input to 2026/12/11
        String data = "2026/12/11";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Exercise exercise = new Exercise() {};
        LocalDate result = exercise.getExerciseDate();

        //Creates expected date to be returned
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate expected = LocalDate.parse("2026/12/11", formatter);

        //Checks thats when 2026/12/11 is inputted, the date value is returned" is returned
        assertEquals(expected, result);
   }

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

   //Boundary test to ensure 1 (the lower boundary) is accepted by getExerciseDuration
   @Test 
   public void lowerBoundaryGetDuration(){
        //Sets user input to 1
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Exercise exercise = new Exercise() {};
        int result = exercise.getExerciseDuration();
    
        //Checks thats when 1 is inputted, an integer of 1 is returned
        assertEquals(1, result);
   }

    //Boundary test to ensure 1000 (the upper boundary) is accepted by getExerciseDuration
   @Test 
   public void upperBoundaryGetDuration(){
        //Sets user input to 1000
        String data = "1000";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Exercise exercise = new Exercise() {};
        int result = exercise.getExerciseDuration();
    
        //Checks thats when 1000 is inputted, an integer of 1000 is returned
        assertEquals(1000, result);
   }

   //Normal test to ensure checkForDouble returns expected value
    @Test 
    public void normalCheckForDouble(){
        Exercise exercise = new Exercise() {};
        boolean test = exercise.checkForDouble("3.5");
        assertEquals(true, test);
    }

    //Erroneous test to ensure checkForDouble returns expected value
    @Test 
    public void erroneousCheckForDouble(){
        Exercise exercise = new Exercise() {};
        boolean test = exercise.checkForDouble("a");
        assertEquals(false, test);
    }

    //Normal test to ensure checkForInt returns expected value
    @Test 
    public void testCheckForInt(){
        Exercise exercise = new Exercise() {};
        boolean test = exercise.checkForInt("3");
        assertEquals(true, test);
    }

    //Erroneous test to ensure checkForInt returns expected value
    @Test 
    public void erroneusCheckForInt(){
        Exercise exercise = new Exercise() {};
        boolean test = exercise.checkForInt("a");
        assertEquals(false, test);

        test = exercise.checkForInt("3.5");
        assertEquals(false, test);
    }

    //Tests logExercise function to ensure it correctly creates a jsonNode of the inputted information
    @Test
    public void testLogExercise() throws IOException{

        //Creates expected jsonNode to be returned
        ObjectMapper mapper = new ObjectMapper();

        //test data to be used
        String json = """
        {
            "Date": "2026-12-05",
            "Exercise Type": "test",
            "Duration": "30"
        }
                """;

        //Converts json string to jsonNode
        JsonNode log = mapper.readTree(json);

        Exercise exercise = new Exercise() {};

        //Sets exercise date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate date = LocalDate.parse("2026/12/05", formatter);
        exercise.setDate(date);

        //Sets exercise duration
        Duration duration = Duration.ofMinutes(30);
        exercise.setDuration(duration);

        //Sets exercise type
        exercise.setExerciseType("test");

        JsonNode result = exercise.logExercise();

        //Compares expected json node to actual json node
        assertEquals(log, result);

    }

   

}
