package com.Gourav.KafkaDemo.Controller;


import com.Gourav.KafkaDemo.Entity.User;
import com.Gourav.KafkaDemo.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserRepo userRepo;

    @PostMapping("/api/user")
    public User createUser(@RequestBody User user){
        return userRepo.save(user);
    }

    @GetMapping("/api/user")
    public List<User>getUser(){
        return userRepo.findAll();
    }
}
