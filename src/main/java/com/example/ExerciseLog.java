package com.example;

import com.fasterxml.jackson.databind.node.ObjectNode;

public class ExerciseLog {
    private ObjectNode jsonNode;

    public void logJson(){
        System.out.println(this.jsonNode);
    }

    public void setJsonNode(ObjectNode jsonNode){
        this.jsonNode = jsonNode;
    }
    
    public ObjectNode getJsonNode() {
        return this.jsonNode;
    }

}
