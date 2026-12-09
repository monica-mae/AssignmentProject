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

    //Erroneous test on getWeightInput to ensure an inputted char is not accepted
    //TC-ExerciseLog-036
    @Test 
    public void erroneousGetWeightInput(){
        //Sets first user input to a and second user input to 5
        String data = "a\n5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(5, test, 0.001);
    }

    //Erroneous test on getWeightInput to ensure 0 is not accepted
    //TC-ExerciseLog-037 / TC-ExerciseLog-038
    @Test 
    public void zeroGetWeightInput(){
        //Sets first user input to 0 and second user input to 5
        String data = "0\n5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(5, test, 0.001);
    }

    //Erroneous test on getWeightInput to ensure negative values are not accepted
    //TC-ExerciseLog-037 / TC-ExerciseLog-038
    @Test 
    public void negativeGetWeightInput(){
        //Sets first user input to -5 and second user input to 5
        String data = "-5\n5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(5, test, 0.001);
    }

    //Erroneous test on getWeightInput to ensure NaN is not accepted
    //TC-ExerciseLog-039/ TC-ExerciseLog-040
    @Test 
    public void nanGetWeightInput(){
        //Sets first user input to NaN and second user input to 5
        String data = "NaN\n5";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getWeightInput();

        assertEquals(5, test, 0.001);
    }

    //Erroneous test on getWeightInput to ensure a value larger than 1000 is not accepted
    //TC-ExerciseLog-041/ TC-ExerciseLog-042
    @Test 
    public void largeGetWeightInput(){
        //Sets first user input to 1005 and second user input to 5
        String data = "1001\n5";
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

    //Erroneous test on getSetsInput() to ensure a char is not accepted
    //TC-ExerciseLog-043
    @Test 
    public void erroneousGetSetsInput(){
        //Sets first user input to "B" and second user input to 3
        String data = "B\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getSetsInput();

        assertEquals(3, test, 0.001);
    }

    //Erroneous test on getSetsInput() to ensure a double is not accepted
    //TC-ExerciseLog-044
    @Test 
    public void doubleGetSetsInput(){
        //Sets first user input to 4.5 and second user input to 3
        String data = "4.5\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getSetsInput();

        assertEquals(3, test, 0.001);
    }

    //Erroneous test on getSetsInput() to ensure zero is not accepted
    //TC-ExerciseLog-045 / TC-ExerciseLog-046
    @Test 
    public void zeroGetSetsInput(){
        //Sets first user input to 0 and second user input to 3
        String data = "0\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getSetsInput();

        assertEquals(3, test, 0.001);
    }

    //Erroneous test on getSetsInput() to ensure a negative value is not accepted
    //TC-ExerciseLog-045 / TC-ExerciseLog-046
    @Test 
    public void negativeGetSetsInput(){
        //Sets first user input to -2 and second user input to 3
        String data = "-2\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getSetsInput();

        assertEquals(3, test, 0.001);
    }

    //Erroneous test on getSetsInput() to ensure NaN is not accepted
    //TC-ExerciseLog-047 / TC-ExerciseLog-048
    @Test 
    public void nanGetSetsInput(){
        //Sets first user input to NaN and second user input to 3
        String data = "NaN\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        WeightLifting weightLifting = new WeightLifting(testUser);
        double test = weightLifting.getSetsInput();

        assertEquals(3, test, 0.001);
    }

    //Erroneous test on getSetsInput() to ensure a value larger than 1000 is not accepted
    //TC-ExerciseLog-049 / TC-ExerciseLog-050
    @Test 
    public void largeGetSetsInput(){
        //Sets first user input to 1001 and second user input to 3
        String data = "1001\n3";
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

    //Erroneous test to ensure that a char value is not accepted as a rep
    //TC-ExerciseLog-051
    @Test 
    public void erroneousGetRepsPerSet(){
        //Sets number of reps to a, 2, 3
        String data = "a\n2\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates instance of weightLifting and sets the number of sets to 3
        WeightLifting weightLifting = new WeightLifting(testUser);
        weightLifting.setSets(2);

        //Calls getRepsPerSet to recieve actual ArrayList
        ArrayList<Integer> reps = weightLifting.getRepsPerSet();

        //Expected array list to be returned
        ArrayList<Integer> expected = new ArrayList<Integer>(){
            {
                add(2);
                add(3);
            }
        };

        //Compares the 2 array lists to ensure they are equal
        assertEquals(expected, reps);
    }

    //Erroneous test to ensure that a double is not accepted as a rep
    //TC-ExerciseLog-052
    @Test 
    public void doubleGetRepsPerSet(){
        //Sets number of reps to 3.5, 2, 3
        String data = "3.5\n2\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates instance of weightLifting and sets the number of sets to 3
        WeightLifting weightLifting = new WeightLifting(testUser);
        weightLifting.setSets(2);

        //Calls getRepsPerSet to recieve actual ArrayList
        ArrayList<Integer> reps = weightLifting.getRepsPerSet();

        //Expected array list to be returned
        ArrayList<Integer> expected = new ArrayList<Integer>(){
            {
                add(2);
                add(3);
            }
        };

        //Compares the 2 array lists to ensure they are equal
        assertEquals(expected, reps);
    }

    //Erroneous test to ensure that zero is not accepted as a rep
    //TC-ExerciseLog-053 / TC-ExerciseLog-054
    @Test 
    public void zeroGetRepsPerSet(){
        //Sets number of reps to 0, 2, 3
        String data = "0\n2\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates instance of weightLifting and sets the number of sets to 3
        WeightLifting weightLifting = new WeightLifting(testUser);
        weightLifting.setSets(2);

        //Calls getRepsPerSet to recieve actual ArrayList
        ArrayList<Integer> reps = weightLifting.getRepsPerSet();

        //Expected array list to be returned
        ArrayList<Integer> expected = new ArrayList<Integer>(){
            {
                add(2);
                add(3);
            }
        };

        //Compares the 2 array lists to ensure they are equal
        assertEquals(expected, reps);
    }

    //Erroneous test to ensure that a negative value is not accepted as a rep
    //TC-ExerciseLog-053 / TC-ExerciseLog-054
    @Test 
    public void negativeGetRepsPerSet(){
        //Sets number of reps to -2 ,2, 3
        String data = "-2\n2\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates instance of weightLifting and sets the number of sets to 3
        WeightLifting weightLifting = new WeightLifting(testUser);
        weightLifting.setSets(2);

        //Calls getRepsPerSet to recieve actual ArrayList
        ArrayList<Integer> reps = weightLifting.getRepsPerSet();

        //Expected array list to be returned
        ArrayList<Integer> expected = new ArrayList<Integer>(){
            {
                add(2);
                add(3);
            }
        };

        //Compares the 2 array lists to ensure they are equal
        assertEquals(expected, reps);
    }

    //Erroneous test to ensure that NaN is not accepted as a rep
    //TC-ExerciseLog-055
    @Test 
    public void nanGetRepsPerSet(){
        //Sets number of reps to NaN, 2, 3
        String data = "NaN\n2\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates instance of weightLifting and sets the number of sets to 3
        WeightLifting weightLifting = new WeightLifting(testUser);
        weightLifting.setSets(2);

        //Calls getRepsPerSet to recieve actual ArrayList
        ArrayList<Integer> reps = weightLifting.getRepsPerSet();

        //Expected array list to be returned
        ArrayList<Integer> expected = new ArrayList<Integer>(){
            {
                add(2);
                add(3);
            }
        };

        //Compares the 2 array lists to ensure they are equal
        assertEquals(expected, reps);
    }

    //Erroneous test to ensure that a value higher than 1000 is not accepted as a rep
    //TC-ExerciseLog-056 / TC-ExerciseLog-057
    @Test 
    public void largeGetRepsPerSet(){
        //Sets number of reps to 1001 ,2, 3
        String data = "1001\n2\n3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        //Creates instance of weightLifting and sets the number of sets to 3
        WeightLifting weightLifting = new WeightLifting(testUser);
        weightLifting.setSets(2);

        //Calls getRepsPerSet to recieve actual ArrayList
        ArrayList<Integer> reps = weightLifting.getRepsPerSet();

        //Expected array list to be returned
        ArrayList<Integer> expected = new ArrayList<Integer>(){
            {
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
        //Sets number of reps to 1 and 1000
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

    //Erroneous test on getNameInput to ensure a blank input is not accepted
    //TC-ExerciseLog-033
    @Test 
    public void blankGetNameInput(){
        //Sets first user input to "" and second user input to "bench press"
        String data = "\nbench press";
        System.setIn(new ByteArrayInputStream(data.getBytes()));   

        WeightLifting weightLifting = new WeightLifting(testUser);
        String test = weightLifting.getNameInput();

        assertEquals("bench press", test);
    }

    //Erroneous test on getNameInput to ensure a blank input with spaces is not accepted
    //TC-ExerciseLog-034 / TC-ExerciseLog-035
    @Test 
    public void spacesGetNameInput(){
        //Sets first user input to " " and second user input to "bench press"
        String data = " \nbench press";
        System.setIn(new ByteArrayInputStream(data.getBytes()));   

        WeightLifting weightLifting = new WeightLifting(testUser);
        String test = weightLifting.getNameInput();

        assertEquals("bench press", test);
    }

}
