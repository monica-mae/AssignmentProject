package com.example;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import com.fasterxml.jackson.databind.node.ArrayNode;

public class UserJsonReader {
    ArrayNode users;

    //Reads JSON file and returns jsonNode of users
    public JsonNode jsonReader() throws IOException{
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(new File("User.json"));
        return jsonNode;
    }

    public String findUser(String email){
        try{
            JsonNode json = jsonReader();
            if (json.isEmpty()){
                return "";
            }
            for (var user : json.get("Users")){
                String userEmail = user.get("email").toString();
                if(userEmail.replace("\"", "").equals(email)){
                    return user.toString();
                }
            
            }

            return "";

        }
        catch(IOException e){
            return "";
        }
    }
}
