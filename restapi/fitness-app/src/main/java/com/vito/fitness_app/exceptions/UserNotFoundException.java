package com.vito.fitness_app.exceptions;

public class UserNotFoundException  extends RuntimeException{
    public UserNotFoundException(String msg){
        super(msg);
    }
    
}
