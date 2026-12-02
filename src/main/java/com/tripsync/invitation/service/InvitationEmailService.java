package com.tripsync.invitation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InvitationEmailService {

    private final JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String mailUserName;
    @Value("${app.invitation.base-url}")
    private String baseUrl;

    public void sendInvitation(String inviteeMail,String tripTitle,String rawToken)
    {
        String invitationUrl = baseUrl+"/invitation/accept?token="+rawToken;

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(mailUserName);
        message.setTo(inviteeMail);
        message.setSubject("Trip Invitation");
        message.setText("You have been invited to join the trip"+tripTitle+"\n\n"
        +"Open the following link to review and accept "+"the invitation:\n"+invitationUrl+"\n\n"+
                "this invitation will expires after 48 hours"+"\n\n"+
                "if you not accepting invitation then you can ignore");

        mailSender.send(message);
    }
}
