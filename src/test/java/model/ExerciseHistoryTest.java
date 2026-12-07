package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.time.Duration;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import com.example.model.ExerciseHistory;
import com.example.model.UserAccount;
import com.example.model.Running;
import com.example.model.Swimming;
import com.example.model.WeightLifting;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;



public class ExerciseHistoryTest {
    private UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
    private ExerciseHistory exerciseHistory = new ExerciseHistory(testUser);
    private ObjectMapper mapper;


    //tests that createRunningArray, correctly adds the expected values into runningHistory
    @Test 
    public void testCreateRunningArray() throws Exception{
        mapper = new ObjectMapper();

        //Test data to be used
        String json = """
        {
            "Date": "2026-12-12",
            "Exercise Type": "Running",
            "Duration": "40",
            "Distance": "3.0",
            "Speed": "4.5 km/h",
            "UserEmail": "sarah@example.com"
        } 
                """;
        //Converts json string to JsonNode
        JsonNode log = mapper.readTree(json);

        //Sets date and duration to expected data types
        LocalDate date = LocalDate.parse("2026-12-12");
        Duration duration = Duration.ofMinutes(40);

        //Creates expected instance of running
        Running running = new Running(date, duration, 3, 4.5);
        
        //Runs createRunningArray, passing in test data
        exerciseHistory.createRunningArray(log, date, duration);

        //Compares the added running instance to expected running instance
        assertEquals(exerciseHistory.getRunningList().get(0).toString(), running.toString());
    }

    //tests that createSwimmingArray, correctly adds the expected values into swimmingHistory
    @Test 
    public void testCreateSwimmingArray() throws Exception{
        mapper = new ObjectMapper();

        //test data to be used
        String json = """
        {
            "Date": "2026-12-12",
            "Exercise Type": "Swimming",
            "Duration": "10",
            "pool length": "30.0",
            "number of laps": "4.0",
            "Speed": "720.0 ft/hr",
            "UserEmail": "sarah@example.com"
        }
                """;

        //Converts json string to jsonNode
        JsonNode log = mapper.readTree(json);

        //Sets date and duration to expected data types
        LocalDate date = LocalDate.parse("2026-12-12");
        Duration duration = Duration.ofMinutes(10);

        //Creates expected instance of swimming
        Swimming swimming = new Swimming(date,duration,30,4,720);

        //Runs createSwimmingArray, passing in test data
        exerciseHistory.createSwimmingArray(log, date, duration);


        //Compares the added swimming instance to expected swimming instance
        assertEquals(exerciseHistory.getSwimmingList().get(0).toString(), swimming.toString());

    }

    //tests that createWeightsArray, correctly adds the expected values into weightsHistory
    @Test 
    public void testCreateWeightsArray() throws Exception{
        mapper = new ObjectMapper();

        //test data to be used
        String json = """
        {
            "Date": "2026-12-12",
            "Exercise Type": "Weight Lifting",
            "Duration": "10",
            "Name": "squats",
            "Weight": "10.0 kg",
            "Sets": "3",
            "Reps/set": "[3, 4, 5]",
            "UserEmail": "sarah@example.com"
        }
                """;

    //Converts json string to jsonNode
        JsonNode log = mapper.readTree(json);

    //Sets date, duration and reps to expected data types
        LocalDate date = LocalDate.parse("2026-12-12");
        Duration duration = Duration.ofMinutes(10);
        ArrayList<Integer> reps = new ArrayList<Integer>() {
            {
                add(3);
                add(4);
                add(5);
            }
        };

        //Creates expected instance of WeightLifting
        WeightLifting weightLifting = new WeightLifting(date, duration, "squats", 3, reps, 10);

        //Runs createWeightsArray, passing in test data
        exerciseHistory.createWeightsArray(log, date, duration);

        //Compares the added WeightLifting instance to expected WeightLifting instance
        assertEquals(exerciseHistory.getWeightsList().get(0).toString(), weightLifting.toString());

    }

}
