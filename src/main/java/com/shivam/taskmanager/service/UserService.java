package com.shivam.taskmanager.service;

import org.springframework.stereotype.Service;

@Service 
public class UserService {

    private final EmailService emailService;

    public UserService(EmailService emailService){

        this.emailService = emailService;
    }

    public String registerUser(){

        return emailService.sendEmail();
    }
    
}
