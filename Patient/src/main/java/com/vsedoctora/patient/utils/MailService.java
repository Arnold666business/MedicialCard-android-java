package com.vsedoctora.patient.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String sendFrom;

    @Value("${spring.mail.send_to}")
    private String sendTo;

    public void sendMessage(String subject){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(sendTo);
        message.setSubject(subject);
        message.setFrom(sendFrom);
        message.setText("Уведомление о новой записи на приём!");

        mailSender.send(message);
    }


}

