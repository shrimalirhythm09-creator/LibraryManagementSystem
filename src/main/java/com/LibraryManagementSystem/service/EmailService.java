package com.LibraryManagementSystem.service;

import org.springframework.http.StreamingHttpOutputMessage;

public interface EmailService {

    void sendEmail(String to, String subject,String body);
}
