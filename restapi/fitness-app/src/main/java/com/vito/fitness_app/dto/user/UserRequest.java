package com.vito.fitness_app.dto.user;

import jakarta.validation.constraints.NotBlank;



public class UserRequest {

    @NotBlank(message = "Username is required")
    private String username;


    public UserRequest(String username){
        this.username = username;
    }

    public String getUsername() {return username;}

    public void setUsername(String username) {this.username = username;}
 
}
