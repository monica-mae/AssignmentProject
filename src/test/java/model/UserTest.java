package model;
import org.junit.Test;

import com.example.model.User;

import static org.junit.Assert.assertEquals;

public class UserTest {
    User user = new User();

    //test capitaliseName() to ensure the string is capitalsied correctlty
    @Test 
    public void testCapitaliseName(){
        String s = user.capitaliseName("john doe");
        assertEquals("John Doe", s);
    }

    //test checkForUpperCase() to ensure it returns if an upperCase character is found
    @Test 
    public void testCheckForUpper(){
        Boolean upperFound = user.checkForUpperCase("Password");
        assertEquals(true, upperFound);
    }
}
