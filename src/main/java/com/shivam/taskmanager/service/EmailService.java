package com.shivam.taskmanager.service;

import org.springframework.stereotype.Service;

@Service 
public class EmailService {
    
    public String sendEmail(){
       return "Email sent successfully";
    }
}
