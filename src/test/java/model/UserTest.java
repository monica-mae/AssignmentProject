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

    //Erroneous test to check that getUserName doesnt accept invalid name (jan1e doe) but does accept second input (jane doe)
    //TC-SignUp-005
    @Test 
    public void erroneousGetUserName(){

        //Sets user input to jane doe
        String data = "jan1e doe\njane doe";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserName();

        assertEquals("Jane Doe", test);
    }

    //Erroneous test to check that getUserName doesnt accept a blank name but does accept second input (jane doe)
    //TC-SignUp-006 / TC-SignUp-007
    @Test 
    public void blankGetUserName(){

        //Sets user input to jane doe
        String data = "\njane doe";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserName();

        assertEquals("Jane Doe", test);
    }


    //Erroneous test to check that getUserName doesnt accept a blank name with a space but does accept second input (jane doe)
    //TC-SignUp-008 / TC-SignUp-009
    @Test 
    public void spaceGetUserName(){

        //Sets user input to jane doe
        String data = " \njane doe";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserName();

        assertEquals("Jane Doe", test);
    }

    //test to check that getUserEmail() returns expected value 
    @Test 
    public void testGetUserEmail(){

        //Sets user input to teSt@exaMple.com
        String data = "teSt@exaMple.com";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserEmail();

        assertEquals("test@example.com", test);
    }

    //erroneous test to check that getUserEmail() rejects first input (jane.doe.example.com) but accepts second input (jane@example.com)
    //TC-SignUp-003
    @Test 
    public void erroneousGetUserEmail(){

        //Sets first user input to jane.doe.example.com and second input to jane@example.com
        String data = "jane.doe.example.com\njane@example.com";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserEmail();

        assertEquals("jane@example.com", test);
    }

    //erroneous test to check that getUserEmail() rejects a blank input but accepts second input (jane@example.com)
    //TC-SignUp-004
    @Test 
    public void blankGetUserEmail(){

        //Sets first user input to blank and second input to jane@example.com
        String data = "\njane@example.com";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserEmail();

        assertEquals("jane@example.com", test);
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

    //Test to check that getUserPassword() doesn't accept a password with less than 8 characters but does accept second input
    //TC-SignUp-010
    @Test 
    public void invalidLengthUserPassword(){
        //Sets first input to pass and second input to Password1234
        String data = "pass\nPassword1234";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserPassword();

        assertEquals("Password1234", test);
    }

    //Test to check that getUserPassword() doesn't accept a password with all lowercase characters
    //TC-SignUp-011
    @Test 
    public void lowerUserPassword(){
        //Sets first input to password1234 and second input to Password1234
        String data = "password1234\nPassword1234";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserPassword();

        assertEquals("Password1234", test);
    }

    //Test to check that getUserPassword() doesn't accept a password with no numberic values
    //TC-SignUp-012
    @Test 
    public void noNumberUserPassword(){
        //Sets first input to Passworddd and second input to Password1234
        String data = "Passworddd\nPassword1234";
        System.setIn(new ByteArrayInputStream(data.getBytes()));

        User user = new User();
        String test = user.getUserPassword();

        assertEquals("Password1234", test);
    }

    //tests sign up feature to ensure it returns expected UserAccount value when sign in is selected
    //TC-SignUp-014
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

    //tests sign up feature to ensure signUp() does not accept incorrect password being inputted
    //TC-SignUp-015
    // @Test 
    // public void erroneousSignUp(){
    //     //Sets first 3 user inputs to have an inccorect password and final 3 user inputs to have a correct input
    //     String data = "1\njane.doe@example.com\nPassword12\n1\\njane.doe@example.com\\nPassword123";
    //     System.setIn(new ByteArrayInputStream(data.getBytes())); 

    //     //Creates instance of User and calls signUp function
    //     User user = new User();
    //     UserAccount testUser = user.signUp();

    //     //Expected user account
    //     UserAccount expected = new UserAccount("Jane Doe","jane.doe@example.com", "Password123");

    //     //Compares the 2 user account's values
    //     assertEquals(expected.getEmail(),testUser.getEmail());
    //     assertEquals(expected.getName(),testUser.getName());
    //     assertEquals(expected.getPassword(),testUser.getPassword());
    // }

}
