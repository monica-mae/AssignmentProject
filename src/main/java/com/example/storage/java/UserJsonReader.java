package com.example.storage.java;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

//This class is used to read User.json, it uses the Jackson dependancy to access the json file and gather the information about user accounts
//This allows users to sign into their accounts

public class UserJsonReader {
    //Constructor
    public UserJsonReader(){

    }

    //Reads JSON file and returns jsonNode of users
    public JsonNode jsonReader() throws IOException{
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(new File("src/main/resources/User.json"));
        return jsonNode;
    }

    //Finds specific user in User.json with passed in email
    public ArrayList<String> findUser(String email){
        //Array list to store information about the retrieved user
        ArrayList<String> userInfo = new ArrayList<>();

        try{
            //Reads User.json
            JsonNode json = jsonReader();
            //If there is no users found, it returns the empty array list
            if (json.isEmpty()){
                return userInfo;
            }
            //If users have been found then it loops through each user
            for (var user : json.get("Users")){
                //Retrieves each user's email
                String userEmail = user.get("email").toString();
                //Compares the retrieved email to the inputted email
                if(userEmail.replace("\"", "").equals(email)){
                    //If the emails are equal, then the user's name, email and password are added to userInfo
                    userInfo.add(userEmail.replace("\"", ""));
                    userInfo.add(user.get("name").toString().replace("\"", ""));
                    userInfo.add(user.get("password").toString().replace("\"", ""));
                    //The userInfo list is returned
                    return userInfo;
                }
            
            }
            //The userInfo list is returned
            return userInfo;
        }
        catch(IOException e){
            return userInfo;
        }
    }
}
