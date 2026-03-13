package com.vito.fitness_app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vito.fitness_app.model.Users;
import com.vito.fitness_app.repository.UserRepository;
import com.vito.fitness_app.dto.user.UserResponse;
import com.vito.fitness_app.dto.user.UserRequest;
import com.vito.fitness_app.exceptions.UserNotFoundException;

import java.util.List;

@Service
public class UserInfoService {
    
    private final UserRepository userRepository;

    @Autowired
    public UserInfoService(UserRepository userRepository){this.userRepository = userRepository;}


    public List<UserResponse> getAllUsers(){
        List<Users> users = userRepository.getAllUsers();

        // Stream the list of users, map them to the UserResponse DTO, then turn it back to a list
        return users
        .stream()
        .map(user -> new UserResponse(user.getId(), user.getUsername()))
        .toList();
    }

    public UserResponse getUser(String username){

        // User UserNotFoundException created in exceptions folder to get rid of optional
        Users user = userRepository.findbyUsername(username)
        .orElseThrow(() -> new UserNotFoundException(username + " not found"));

        UserResponse retUser = new UserResponse(user.getId(), user.getUsername());

        return retUser;
    }


}
