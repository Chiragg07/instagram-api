package com.Instagram.instagram_api.controller;

import com.Instagram.instagram_api.Service.UserService;
import com.Instagram.instagram_api.exceptions.UserException;
import com.Instagram.instagram_api.modal.User;
import com.Instagram.instagram_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/signup")
    public ResponseEntity<User> registerUserHandler(@RequestBody User user) throws UserException {
        User createdUser = userService.registerUser(user);

        return new ResponseEntity<User>(createdUser, HttpStatus.OK);
    }


    @GetMapping("/signin")
    public ResponseEntity<User> signinHandler(Authentication auth) {

        if(auth == null){
            throw new BadCredentialsException("No authentication found. Login first.");
        }

        Optional<User> opt = userRepository.findByEmail(auth.getName());

        if(opt.isPresent()){
            return new ResponseEntity<>(opt.get(), HttpStatus.ACCEPTED);
        }

        throw new BadCredentialsException("invalid username or password");
    }

}



