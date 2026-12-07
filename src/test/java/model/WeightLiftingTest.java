package model;
import org.junit.Test;

import com.example.model.UserAccount;
import com.example.model.WeightLifting;

import static org.junit.Assert.assertEquals;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;

public class WeightLiftingTest {
    UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
    

    //Normal test on getWeightInput to ensure a positive integer is accepted
    @Test 
    public void normalGetWeightInput(){
        //Sets user input to 5
        String data = "5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(5, test, 0.001);
    }

    // test on getWeightInput to ensure 1 (The lower boundary) is accepted
    @Test 
    public void lowerBoundaryGetWeight(){
        //Sets user input to 1
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(1, test, 0.001);
    }

    //test on getWeightInput to ensure 1000 (The upper boundary) is accepted
    @Test 
    public void upperBoundaryGetWeight(){
        //Sets user input to 1000
        String data = "1000";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(1000, test, 0.001);
    }

    //Normal test on getSetsInput() to ensure a positive integer is accepted
    @Test 
    public void normalGetSetsInput(){
        //Sets user input to 3
        String data = "3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getSetsInput();

        assertEquals(3, test, 0.001);
    }


    //boundary test on getSetsInput() to ensure 1 (the lower boundary) is accepted
    @Test 
    public void lowerBoundaryGetSets(){
        //Sets user input to 1
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getSetsInput();

        assertEquals(1, test, 0.001);
    }

    //boundary test on getSetsInput() to ensure 1000 (the upper boundary) is accepted
    @Test 
    public void upperBoundaryGetSets(){
        //Sets user input to 1000
        String data = "1000";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getSetsInput();

        assertEquals(1000, test, 0.001);
    }

    @Test 
    public void normalGetRepsPerSet(){
        //Sets number of reps to 1, 2 and 3
        String data = "1\n2\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates instance of weightLifting and sets the number of sets to 3
        WeightLifting weightLifting = new WeightLifting(testUser);
        weightLifting.setSets(3);

        //Calls getRepsPerSet to recieve actual ArrayList
        ArrayList<Integer> reps = weightLifting.getRepsPerSet();

        //Expected array list to be returned
        ArrayList<Integer> expected = new ArrayList<Integer>(){
            {
                add(1);
                add(2);
                add(3);
            }
        };

        //Compares the 2 array lists to ensure they are equal
        assertEquals(expected, reps);
    }

    //tests the boundaries on getRepsPerSet()
    @Test 
    public void boundaryGetRepsPerSet(){
        //Sets number of reps to 1, 2 and 3
        String data = "1\n1000";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates instance of weightLifting and sets the number of sets to 3
        WeightLifting weightLifting = new WeightLifting(testUser);
        weightLifting.setSets(2);

        //Calls getRepsPerSet to recieve actual ArrayList
        ArrayList<Integer> reps = weightLifting.getRepsPerSet();

        //Expected array list to be returned
        ArrayList<Integer> expected = new ArrayList<Integer>(){
            {
                add(1);
                add(1000);
            }
        };

        //Compares the 2 array lists to ensure they are equal
        assertEquals(expected, reps);
    }

    //Normal test on getNameInput to ensure a valid, non-empty string is accepted
    @Test 
    public void normalGetNameInput(){
        //Sets user input to bench press
        String data = "bench press";
        System.setIn(new ByteArrayInputStream(data.getBytes()));   

        WeightLifting weightLifting = new WeightLifting(testUser);
        String test = weightLifting.getNameInput();

        assertEquals("bench press", test);
    }

}
