package com.example.storage.java;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import com.fasterxml.jackson.databind.node.ArrayNode;


import com.fasterxml.jackson.databind.node.ObjectNode;

public class ExerciseLog {
    private ObjectNode jsonNode;

    public void logJson(){
        System.out.println(this.jsonNode);
        try{
            jsonWriter();
        }
        catch(IOException e){
                System.out.println("Error adding exercise: " + e);
        }
        
    }

    public void setJsonNode(ObjectNode jsonNode){
        this.jsonNode = jsonNode;
    }
    
    public ObjectNode getJsonNode() {
        return this.jsonNode;
    }

    public JsonNode jsonReader() throws IOException{
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode exerciseLogs = objectMapper.readTree(new File("Exercise.json"));
        return exerciseLogs;
    }

    public void jsonWriter() throws IOException{
        ObjectMapper objectMapper = new ObjectMapper();
        ArrayNode exerciseLogs = objectMapper.createArrayNode();
        ObjectNode exercise = objectMapper.convertValue(jsonNode, ObjectNode.class);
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

        updatedJson.set("Exercise",exerciseLogs);
        objectMapper.writeValue(new File("Exercise.json"), updatedJson);
    }
}
