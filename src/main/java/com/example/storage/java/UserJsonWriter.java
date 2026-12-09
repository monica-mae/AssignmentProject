package com.example.storage.java;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.example.model.UserAccount;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import java.io.File;
import java.io.IOException;

//This class is used to write to User.json, it uses the Jackson dependancy to append the json file to permanently store information about user accounts
//This allows users to create a new account that they can later sign into

public class UserJsonWriter {

    //constructor
    public UserJsonWriter(){
        
    }

    UserJsonReader userJsonReader = new UserJsonReader();

    //Adds new user to User.json
    public UserAccount jsonWriter(String name, String email, String password) throws IOException{
        ObjectMapper objectMapper = new ObjectMapper();
        //ArrayNode to store all user info
        ArrayNode users = objectMapper.createArrayNode();

        //Uses user input of name and email and create a new userAccount
        UserAccount userAccount = new UserAccount(name, email, password);
        //Converts the userAccount to an ObjectNode
        ObjectNode user = objectMapper.convertValue(userAccount, ObjectNode.class);

        //Calls read function to retrieve current users in JSON file
        JsonNode json = userJsonReader.jsonReader();
        ObjectNode updatedJson = objectMapper.createObjectNode();

        //Checks if there is already an existing user in the JSON file
        if (!json.isEmpty()) {
            //If the JSON is not empty, the new user is added to the array of users
            users = (ArrayNode) json.get("Users");
            users.add(user);
        }
        else{
            //If the JSON is empty then the user is added as the only user within the array
            users.add(user);
        }
        //Sets the JSON array of users and writes it to the JSON file
        updatedJson.set("Users",users);
        objectMapper.writeValue(new File("src/main/resources/User.json"), updatedJson);

        return userAccount;
    }
}
