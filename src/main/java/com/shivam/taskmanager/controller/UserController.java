package com.shivam.taskmanager.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shivam.taskmanager.service.UserService;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * InnerUserController
 */


@RestController 
public class UserController {
    
    private  final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping ("/test")
    public String test(){
        return userService.registerUser();
    }

    @GetMapping("/api/v1/tasks")
    public String getMethodName(@RequestParam String param) {
        return "Create";
    }
    
}
