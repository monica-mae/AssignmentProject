package model;
import org.junit.Test;

import com.example.Main;

import static org.junit.Assert.assertEquals;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Scanner;


public class MainTest {

    //Normal test to verify that chooseExerciseType works correctly
    @Test
    public void normalChooseExerciseType(){

        //Sets user input to 2
        String data = "2";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Main main = new Main();
        String result = main.chooseExerciseType();

        //Checks thats when 2 is inputted, "Swimming" is returned
        assertEquals("Swimming", result);
    }


    //Boundary test to verify that chooseExerciseType works correctly when a boundary is hit
    @Test 
    public void boundaryChooseExerciseType(){

        //Sets user input to 1
        String data = "1";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Main main = new Main();
        String result = main.chooseExerciseType();

        //Checks that when 1 is inputted, "Running" is returned
        assertEquals("Running", result);
    }

    //tests checkUserOptions to ensure it accuractly returns the option selected
    @Test 
    public void normalTestUserOption(){
        //Creates a hashmap of different exercise types
        HashMap<String, String> exerciseTypes = new HashMap<>();
        exerciseTypes.put("1", "Running");
        exerciseTypes.put("2", "Swimming");
        exerciseTypes.put("3", "Weight lifting");

        String data = "2";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Main main = new Main();
        Scanner scanner = new Scanner(System.in);
        String result = main.checkUserOption(exerciseTypes,scanner);

        //Checks that when 2 is inputted, "2" is returned
        assertEquals("2", result);
    }

    @Test 
    public void boundaryTestUserOption(){
        //Creates a hashmap of different exercise types
        HashMap<String, String> exerciseTypes = new HashMap<>();
        exerciseTypes.put("1", "Running");
        exerciseTypes.put("2", "Swimming");
        exerciseTypes.put("3", "Weight lifting");

        String data = "3";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        Main main = new Main();
        Scanner scanner = new Scanner(System.in);
        String result = main.checkUserOption(exerciseTypes,scanner);

        //Checks that when 3 is inputted, "3" is returned
        assertEquals("3", result);
    }






}
