package model;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

import com.example.model.java.UserAccount;
import com.example.model.java.WeightLifting;

public class WeightLiftingTest {
    UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
    WeightLifting weightLifting = new WeightLifting(testUser);

    //Normal test to ensure checkForInt returns accurate value
    @Test 
    public void testCheckForInt(){
        boolean test = weightLifting.checkForInt("3");
        assertEquals(true, test);
    }

    //Erroneous test to ensure checkFor Int returns accurate value
    @Test 
    public void erroneusCheckForInt(){
        boolean test = weightLifting.checkForInt("a");
        assertEquals(false, test);

        test = weightLifting.checkForInt("3.5");
        assertEquals(false, test);
    }

    @Test 
    public void normalCheckForDouble(){
        boolean test = weightLifting.checkForDouble("3.5");
        assertEquals(true, test);
    }

    @Test 
    public void erroneousCheckForDouble(){
        boolean test = weightLifting.checkForDouble("a");
        assertEquals(false, test);
    }
}
