package com.example.votify.service.contracts;

public interface EmailService {

        void sendEmail(String to, String subject, String text);
}
