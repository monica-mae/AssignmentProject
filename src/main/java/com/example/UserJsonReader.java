package com.example;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.databind.node.ArrayNode;

public class UserJsonReader {
    ArrayNode users;

    //Reads JSON file and returns jsonNode of users
    public JsonNode jsonReader() throws IOException{
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(new File("User.json"));
        return jsonNode;
    }

    public ArrayList<String> findUser(String email){
        ArrayList userInfo = new ArrayList<>();
        try{
            JsonNode json = jsonReader();
            if (json.isEmpty()){
                return userInfo;
            }
            for (var user : json.get("Users")){
                String userEmail = user.get("email").toString();
                if(userEmail.replace("\"", "").equals(email)){
                    // System.out.println(userEmail.replace("\"", ""));
                    // System.out.println(user.get("name").toString().replace("\"", ""));
                    // System.out.println(user.get("password").toString().replace("\"", ""));
                    userInfo.add(userEmail.replace("\"", ""));
                    userInfo.add(user.get("name").toString().replace("\"", ""));
                    userInfo.add(user.get("password").toString().replace("\"", ""));
                    // userInfo.add(user.get("name").replace("\"", ""));
                    // return user.toString();
                    return userInfo;
                }
            
            }

            return userInfo;

        }
        catch(IOException e){
            return userInfo;
        }
    }
}
