package model;
import org.junit.Test;

import com.example.model.Running;
import com.example.model.UserAccount;

import static org.junit.Assert.assertEquals;

import java.io.ByteArrayInputStream;
import java.time.Duration;

public class RunningTest {
    UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
    
    Duration duration;
    Double distance;

    //Normal test to check calculateSpeed() works correctly
    @Test 
    public void testSpeedCalculation(){
        duration = Duration.ofMinutes(30);
        distance = 5.0;
        Running running = new Running(testUser);
        double speed = running.calculateSpeed(distance, duration);
        assertEquals(10.0, speed, 0.001);
    }


    //Normal test to check that getDistanceInput() correclty returns a double of the inputted value
    @Test 
    public void normalGetDistanceInput(){
        String data = "5.4";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Running running = new Running(testUser);
        double test = running.getDistanceInput();
        assertEquals(5.4, test,0.001);
    }

    //Boundary test to check that getDistanceInput() correclty returns a double of the inputted value when 1 (The lower boundary) is inputted
    @Test 
    public void lowerBoundaryGetDistance(){
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Running running = new Running(testUser);
        double test = running.getDistanceInput();
        assertEquals(1, test,0.001);
    }

    //Erroneous test to check that getDistanceInput() doesn't accept an invalid input
    //TC-ExerciseLog-009 / TC-ExerciseLog-010
    @Test 
    public void erroneousGetDistance(){
        //Sets first user input to a.5 and second user input to 5
        String data = "a.5\n5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Running running = new Running(testUser);
        double test = running.getDistanceInput();
        assertEquals(5, test,0.001);
    }

    //Erroneous test to check that getDistanceInput() doesn't accept a value less than 1
    //TC-ExerciseLog-011 / TC-ExerciseLog-012
    @Test 
    public void negativeGetDistance(){
        //Sets first user input to -5 and second user input to 5
        String data = "-5\n5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Running running = new Running(testUser);
        double test = running.getDistanceInput();
        assertEquals(5, test,0.001);
    }

    //Erroneous test to check that getDistanceInput() doesn't accept a value higher than 1000
    //TC-ExerciseLog-013/ TC-ExerciseLog-014
    @Test 
    public void largeGetDistance(){
        //Sets first user input to 1000 and second user input to 5
        String data = "1005\n5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Running running = new Running(testUser);
        double test = running.getDistanceInput();
        assertEquals(5, test,0.001);
    }

     //Erroneous test to check that getDistanceInput() doesn't accept NaN
    //TC-ExerciseLog-015/ TC-ExerciseLog-016
    @Test 
    public void nanGetDistance(){
        //Sets first user input to NaN and second user input to 5
        String data = "NaN\n5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Running running = new Running(testUser);
        double test = running.getDistanceInput();
        assertEquals(5, test,0.001);
    }



    //Boundary test to check that getDistanceInput() correclty returns a double of the inputted value when 1000 (The upper boundary) is inputted
    @Test 
    public void upperBoundaryGetDistance(){
        String data = "1000";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Running running = new Running(testUser);
        double test = running.getDistanceInput();
        assertEquals(1000, test,0.001);
    }
}
