package com.jg.climalert.services;

import com.jg.climalert.models.entities.Alert;
import com.jg.climalert.models.entities.Weather;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    @Value("${email.receiversList}")
    private String[] receivers;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }


    @Async
    public void sendAlert(Alert alert){
        try {

            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom(senderEmail);
            message.setTo(receivers);
            message.setSubject(alert.getSubject());

            message.setText(alert.getText());

            mailSender.send(message);
            System.out.println("Alertas Enviadas!");

        } catch (Exception e) {
            System.err.println("No se pudo enviar la alerta: " + e.getMessage());
        }


    }



}

