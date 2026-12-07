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
