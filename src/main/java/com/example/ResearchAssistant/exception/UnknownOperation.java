package com.example.ResearchAssistant.exception;

public class UnknownOperation extends RuntimeException{
    public UnknownOperation(String message){
        super(message);
    }
}