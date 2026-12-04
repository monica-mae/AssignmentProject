package model;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.util.Date;

import com.example.model.java.ExerciseHistory;
import com.example.model.java.UserAccount;


public class ExerciseHistoryTest {
    UserAccount testUser = new UserAccount("Jane", "jane@example.com","Password1234");
    ExerciseHistory exerciseHistory = new ExerciseHistory(testUser);

    //Normal test to ensure monthToNum returns the correct int value
    @Test 
    public void normalMonthToNum(){
        int test = exerciseHistory.monthToNum("Nov");
        assertEquals(11, test);

        test = exerciseHistory.monthToNum("Jun");
        assertEquals(6, test);
    }

    //Boundary test to ensure monthToNum returns the correct value when using the first and final month
    @Test 
    public void boundaryMonthToNum(){
        int test = exerciseHistory.monthToNum("Jan");
        assertEquals(1, test);

        test = exerciseHistory.monthToNum("Dec");
        assertEquals(12, test);   
    }

    //Normal test to ensure formatDate works correctly
    @Test 
    public void normalFormatDate(){
        Date expected = new Date("2026/11/12");
        Date test = exerciseHistory.formatDate("Thu Nov 12 00:00:00 GMT 2026");
        assertEquals(expected,test);
    }


}
