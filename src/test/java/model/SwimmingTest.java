package model;
import org.junit.Test;

import com.example.model.Swimming;
import com.example.model.UserAccount;

import static org.junit.Assert.assertEquals;

import java.io.ByteArrayInputStream;
import java.time.Duration;

public class SwimmingTest {
    UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");

    //tests calculateSpeed() function to ensure it works as expected
    @Test 
    public void testCalculateSpeed(){
        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Sets duration and distance to test data
        Duration duration = Duration.ofMinutes(20);
        double distance = 3.5;

        //Runs function to recieve actual result
        double speed = swimming.calculateSpeed(distance, duration);

        //Compares expected result to actual result
        assertEquals(10.5, speed, 0.001);
    }

    //Normal test on getLengthInput() function to ensure it works as expected when normal data is inputted
    @Test 
    public void testGetLength(){
        //Sets user input for function
        String data = "30.5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLengthInput();

        //Compares expected result to actual result
        assertEquals(30.5, result, 0.001);
    }

    //Erroneous test on getLengthInput() function to ensure a user cannot input an invalid pool length
    //TC-ExerciseLog-018
    @Test 
    public void erroneousGetLength(){
        //Sets first user input to "d" and second user input to 30.5
        String data = "d\n30.5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLengthInput();

        //Compares expected result to actual result
        assertEquals(30.5, result, 0.001);
    }

    //Erroneous test on getLengthInput() function to ensure a user cannot input a value of 0
    //TC-ExerciseLog-019 / TC-ExerciseLog-020
    @Test 
    public void zeroGetLength(){
        //Sets first user input to 0 and second user input to 30.5
        String data = "0\n30.5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLengthInput();

        //Compares expected result to actual result
        assertEquals(30.5, result, 0.001);
    }

    //Erroneous test on getLengthInput() function to ensure a user cannot input a negative value 
    //TC-ExerciseLog-019 / TC-ExerciseLog-020
    @Test 
    public void negativeGetLength(){
        //Sets first user input to -3 and second user input to 30.5
        String data = "-3\n30.5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLengthInput();

        //Compares expected result to actual result
        assertEquals(30.5, result, 0.001);
    }

    //Erroneous test on getLengthInput() function to ensure a user cannot input NaN
    //TC-ExerciseLog-021 / TC-ExerciseLog-022
    @Test 
    public void nanGetLength(){
        //Sets first user input to NaN and second user input to 30.5
        String data = "NaN\n30.5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLengthInput();

        //Compares expected result to actual result
        assertEquals(30.5, result, 0.001);
    }

    //Erroneous test on getLengthInput() function to ensure a user cannot input a value higher than 1000
    //TC-ExerciseLog-023 / TC-ExerciseLog-024
    @Test 
    public void largeGetLength(){
        //Sets first user input to 1005 and second user input to 30.5
        String data = "1005\n30.5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLengthInput();

        //Compares expected result to actual result
        assertEquals(30.5, result, 0.001);
    }

    //Boundary test on getLengthInput () function to ensure 1 (the lower boundary) is accepted
    @Test 
    public void lowerBoundaryGetLength(){
        //Sets user input for function
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLengthInput();

        //Compares expected result to actual result
        assertEquals(1, result, 0.001);
    }

    //Boundary test on getLengthInput () function to ensure 1000 (the upper boundary) is accepted
     @Test 
    public void upperBoundaryGetLength(){
        //Sets user input for function
        String data = "1000";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLengthInput();

        //Compares expected result to actual result
        assertEquals(1000, result, 0.001);
    }

    //Normal test to verify that a user can input a number of laps
    @Test 
    public void testGetLaps(){
        //Sets user input for function
        String data = "10";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(10, result, 0.001);
    }

    //erroneous test to verify that getLapsInput() does not accept char values
    //TC-ExerciseLog-025
    @Test 
    public void erroneousGetLaps(){
        //Sets first user input to "a" and second user input to 10
        String data = "a\n10";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(10, result, 0.001);
    }

    //erroneous test to verify that getLapsInput() does not accept 0
    //TC-ExerciseLog-026 / TC-ExerciseLog-027
    @Test 
    public void zeroGetLaps(){
        //Sets first user input to 0 and second user input to 10
        String data = "0\n10";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(10, result, 0.001);
    }

    //erroneous test to verify that getLapsInput() does not accept negative values
    //TC-ExerciseLog-026 / TC-ExerciseLog-027
    @Test 
    public void negativeGetLaps(){
        //Sets first user input to -3 and second user input to 10
        String data = "-3\n10";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(10, result, 0.001);
    }


    //erroneous test to verify that getLapsInput() does not accept NaN as an input
    //TC-ExerciseLog-028 / TC-ExerciseLog-029
    @Test 
    public void nanGetLaps(){
        //Sets first user input to NaN and second user input to 10
        String data = "NaN\n10";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(10, result, 0.001);
    }

    //erroneous test to verify that getLapsInput() does not accept values higher than 1000
    //TC-ExerciseLog-030/ TC-ExerciseLog-031
    @Test 
    public void largeGetLaps(){
        //Sets first user input to 1005 and second user input to 10
        String data = "1005\n10";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(10, result, 0.001);
    }


    //Boundary test to verify that a user can input 1 (the lower boundary) for number of laps
    @Test 
    public void lowerBoundaryGetLaps(){
        //Sets user input for function
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(1, result, 0.001);
    }

    //Boundary test to verify that a user can input 1000 (the upper boundary) for number of laps
    @Test 
    public void upperBoundaryGetLaps(){
        //Sets user input for function
        String data = "1000";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates object of Swimming class
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(1000, result, 0.001);
    }
}
