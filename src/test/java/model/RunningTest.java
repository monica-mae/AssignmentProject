package model;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

import java.time.Duration;

import com.example.model.java.Running;
import com.example.model.java.UserAccount;

public class RunningTest {
    UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
    Running running = new Running(testUser);
    Duration duration;
    Double distance;

    //Normal test to check calculateSpeed works correctly
    @Test 
    public void testSpeedCalculation(){
        duration = Duration.ofMinutes(30);
        distance = 5.0;
        double speed = running.calculateSpeed(distance, duration);
        assertEquals(10.0, speed, 0.001);
    }

    @Test 
    public void normalCheckForDouble(){
        boolean test = running.checkForDouble("2.6");
        assertEquals(true, test);
    }

    @Test 
    public void erroneousCheckForDouble(){
        boolean test = running.checkForDouble("s");
        assertEquals(false, test);
    }
}
