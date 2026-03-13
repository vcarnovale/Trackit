package com.vito.fitness_app.controller;


import com.vito.fitness_app.service.UserInfoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.vito.fitness_app.dto.user.UserRequest;
import com.vito.fitness_app.dto.user.UserResponse;


import java.util.List;


@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserInfoService userInfoService;

    @Autowired
    public UserController (UserInfoService userInfoService) {this.userInfoService=userInfoService;}

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK)
                             .body(userInfoService.getAllUsers());}

    @GetMapping("/{username}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String username) {
        return ResponseEntity.status(HttpStatus.OK).body(userInfoService.getUser(username));

    }

    
}
