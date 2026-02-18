package com.example.userbackend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    
    @GetMapping
    public List<User> getUsers() {
        return userRepository.findAll();
    }

   
    @PostMapping
    public String addUser(@RequestBody User user) {
        userRepository.save(user);
        return "User added";  
    }
}
