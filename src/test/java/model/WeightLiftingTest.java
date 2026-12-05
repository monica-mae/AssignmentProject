package model;
import org.junit.Test;

import com.example.model.UserAccount;
import com.example.model.WeightLifting;

import static org.junit.Assert.assertEquals;

import java.io.ByteArrayInputStream;

public class WeightLiftingTest {
    UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
    

    //Normal test to ensure checkForInt returns accurate value
    @Test 
    public void testCheckForInt(){
        WeightLifting weightLifting = new WeightLifting(testUser);
        boolean test = weightLifting.checkForInt("3");
        assertEquals(true, test);
    }

    //Erroneous test to ensure checkFor Int returns accurate value
    @Test 
    public void erroneusCheckForInt(){
        WeightLifting weightLifting = new WeightLifting(testUser);
        boolean test = weightLifting.checkForInt("a");
        assertEquals(false, test);

        test = weightLifting.checkForInt("3.5");
        assertEquals(false, test);
    }

    //Normal test on getWeightInput to ensure a poaitive integer is accepted
    @Test 
    public void normalGetWeightInput(){
        //Sets user input to 5
        String data = "5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(5, test, 0.001);
    }

    // test on getWeightInput to ensure a poaitive integer is accepted
    @Test 
    public void boundaryGetWeightInput(){
        //Sets user input to 1
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(1, test, 0.001);
    }


}
