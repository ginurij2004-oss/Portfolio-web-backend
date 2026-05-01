package com.ginuri.portfolio_backend.service;

import com.ginuri.portfolio_backend.dto.ContactRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendContactMessage(ContactRequest request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("ginurij2004@gmail.com");
        message.setSubject("Portfolio Contact: " + request.getSubject());
        message.setText(
                "Name: " + request.getName() + "\n" +
                        "Email: " + request.getEmail() + "\n\n" +
                        "Message:\n" + request.getMessage());

        mailSender.send(message);
    }
}
