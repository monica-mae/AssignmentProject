package model;
import org.junit.Test;

import com.example.model.java.User;

import static org.junit.Assert.assertEquals;

public class UserTest {
    User user = new User();

    //test capitaliseFirstLetter() to ensure the string is capitalsied correctlty
    @Test 
    public void testCapitaliseFirstLetter(){
        String s = user.capitaliseFirstLetter("john doe");
        assertEquals("John Doe", s);
    }

    //test checkForUpperCase() to ensure it returns if an upperCase character is found
    @Test 
    public void testCheckForUpper(){
        Boolean upperFound = user.checkForUpperCase("Password");
        assertEquals(true, upperFound);
    }
}
