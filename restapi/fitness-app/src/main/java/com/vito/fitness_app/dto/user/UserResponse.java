package com.vito.fitness_app.dto.user;

import jakarta.validation.constraints.NotBlank;

public class UserResponse {
    

    private Long id;
    private String username;

    public UserResponse(Long id, String username){
        this.id = id;
        this.username = username;
    }

    public String getUsername() {return this.username; }
    public Long getUserid() {return this.id;}
    
    
}
