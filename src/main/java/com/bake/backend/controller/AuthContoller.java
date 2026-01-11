package com.bake.backend.controller;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bake.backend.models.Users;
import com.bake.backend.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthContoller {
    private final UserRepository userRepo;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthContoller(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // ===Sign up Method
    @PostMapping("/signup")
    public String signup(@RequestBody Users users) {
        Optional<Users> existingUser = userRepo.findByEmail(users.getEmail());
        if (existingUser.isPresent()) {
            return "This Email is already Taken";
        }
        users.setPassword(passwordEncoder.encode(users.getPassword()));
                userRepo.save(users);

        return "SuccessFully Registerd";
    }
    
    //===Login==
    @PostMapping("/login")
    public String login(@RequestBody Users users){
    Optional<Users>userDetails=userRepo.findByEmail(users.getEmail());
    if(userDetails.isEmpty()){
        return  "No user Found";
    }
       boolean isMatch = passwordEncoder.matches(
                users.getPassword(),
                userDetails.get().getPassword()
        );
        if(!isMatch){
            return "Pasword does not match";
        }
        return "Login SuccessFull";
    }
 
}