package model;
import org.junit.Test;

import com.example.model.Swimming;
import com.example.model.UserAccount;

import static org.junit.Assert.assertEquals;

import java.io.ByteArrayInputStream;
import java.time.Duration;

public class SwimmingTest {

    //tests calculateSpeed() function to ensure it works as expected
    @Test 
    public void testCalculateSpeed(){
        //Creates object of Swimming class
        UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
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
        UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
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
        UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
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
        UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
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
        UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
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
        UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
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
        UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
        Swimming swimming = new Swimming(testUser);

        //Runs function to receive actual result
        double result = swimming.getLapsInput();

        //Compares expected result to actual result
        assertEquals(1000, result, 0.001);
    }
}
