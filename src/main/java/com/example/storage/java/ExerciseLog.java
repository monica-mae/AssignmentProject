package com.example.storage.java;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import com.fasterxml.jackson.databind.node.ArrayNode;


import com.fasterxml.jackson.databind.node.ObjectNode;

//This class reads and writes to Exercise.json. It uses the Jackson dependancy to to append the json file to permanently store exercise logs
//This allows users to track their exercise over time, rather than using temporary storage which gets lost after the system finishes

public class ExerciseLog {
    //Parameters
    private ObjectNode jsonNode;

    //Constructor
    public ExerciseLog(){

    }

    //Getters and setters
    public void setJsonNode(ObjectNode jsonNode){
        this.jsonNode = jsonNode;
    }
    
    public ObjectNode getJsonNode() {
        return this.jsonNode;
    }


    //Functions

    //Calls json writer in try catch statement to prevent IO error breaking system
    public void logJson(){
        try{
            jsonWriter();
        }
        catch(IOException e){
                System.out.println("Error adding exercise: " + e);
        }
        
    }

    //Reads Exercise.json and stores it into jsonNode
    public JsonNode jsonReader() throws IOException{
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode exerciseLogs = objectMapper.readTree(new File("src/main/resources/Exercise.json"));
        return exerciseLogs;
    }

    //Writes to Exercise.json
    public void jsonWriter() throws IOException{
        ObjectMapper objectMapper = new ObjectMapper();
        ArrayNode exerciseLogs = objectMapper.createArrayNode();
        JsonNode json = jsonReader();
        ObjectNode updatedJson = objectMapper.createObjectNode();

        if (!json.isEmpty()) {
            //If the JSON is not empty, the new exercise log is added to the array 
            exerciseLogs = (ArrayNode) json.get("Exercise");
            exerciseLogs.add(jsonNode);
        }
        else{
            //If the JSON is empty then the exercise log is added as the only item within the array
            exerciseLogs.add(jsonNode);
        }

        //Updates JSON and writes the new object node to Exercise.json
        updatedJson.set("Exercise",exerciseLogs);
        objectMapper.writeValue(new File("src/main/resources/Exercise.json"), updatedJson);
    }
}
