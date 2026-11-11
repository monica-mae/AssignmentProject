import org.junit.Test;
import static org.junit.Assert.assertEquals;

import java.time.Duration;
import com.example.Running;

public class RunningTest {
    Running running = new Running();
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

    //Erronious test to check that 
}
