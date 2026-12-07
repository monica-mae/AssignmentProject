package model;
import org.junit.Test;
import com.example.model.User;
import com.example.model.UserAccount;
import static org.junit.Assert.assertEquals;
import java.io.ByteArrayInputStream;

public class UserTest {

    //test capitaliseName() to ensure the string is capitalsied correctlty
    @Test 
    public void testCapitaliseName(){
        User user = new User();
        String s = user.capitaliseName("john doe");
        assertEquals("John Doe", s);
    }

    //test checkForUpperCase() to ensure it returns if an upperCase character is found
    @Test 
    public void testCheckForUpper(){
        User user = new User();
        Boolean upperFound = user.checkForUpperCase("Password");
        assertEquals(true, upperFound);
    }

    //Test to check that getUserName() returns expected value
    @Test 
    public void testGetUserName(){

        //Sets user input to jane doe
        String data = "jane doe";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserName();

        assertEquals("Jane Doe", test);
    }

    //test to check that getUserEmail() returns expected value
    @Test 
    public void testGetUserEmail(){

        //Sets user input to test@example.com
        String data = "teSt@exaMple.com";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserEmail();

        assertEquals("test@example.com", test);
    }

    //Test to check that getUserPassword() accepts password that meets all requirements
    @Test 
    public void testGetUserPassword(){
        //Sets user input to Password1234
        String data = "Password1234";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserPassword();

        assertEquals("Password1234", test);
    }

    //tests sign up feature to ensure it returns expected UserAccount value when sign in is selected
    @Test 
    public void testSignUp(){
        //Sets user inputs to guide function
        String data = "1\njane.doe@example.com\nPassword123";
        System.setIn(new ByteArrayInputStream(data.getBytes())); 

        //Creates instance of User and calls signUp function
        User user = new User();
        UserAccount testUser = user.signUp();

        //Expected user account
        UserAccount expected = new UserAccount("Jane Doe","jane.doe@example.com", "Password123");

        //Compares the 2 user account's values
        assertEquals(expected.getEmail(),testUser.getEmail());
        assertEquals(expected.getName(),testUser.getName());
        assertEquals(expected.getPassword(),testUser.getPassword());
    }

}
