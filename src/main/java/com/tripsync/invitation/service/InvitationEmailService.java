package com.tripsync.invitation.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Slf4j
@Service
@RequiredArgsConstructor
public class InvitationEmailService {

    private static final String RESEND_EMAILS_URL = "https://api.resend.com/emails";

    private final RestClient restClient;

    @Value("${RESEND_API_KEY}")
    private String resendApiKey;

    @Value("${RESEND_FROM_EMAIL:onboarding@resend.dev}")
    private String fromEmail;

    @Value("${app.invitation.base-url}")
    private String baseUrl;

    public void sendInvitation(String inviteeEmail, String tripTitle, String rawToken) {

        String invitationUrl = baseUrl + "/invitation/accept?token="
                + URLEncoder.encode(rawToken, StandardCharsets.UTF_8);

        String emailBody = "You have been invited to join the trip: " + tripTitle + "\n\n"
                + "Open the following link to review and accept the invitation:\n"
                + invitationUrl + "\n\n"
                + "This invitation will expire after 48 hours.\n"
                + "If you do not want to accept the invitation, you can ignore this email.";

        Map<String, Object> requestBody = Map.of(
                "from", fromEmail,
                "to", List.of(inviteeEmail),
                "subject", "You're invited to join " + tripTitle,
                "text", emailBody
        );

        try {
            restClient.post()
                    .uri(RESEND_EMAILS_URL)
                    .header("Authorization", "Bearer " + resendApiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(requestBody)
                    .retrieve()
                    .toBodilessEntity();

            log.info("Invitation email sent to {}", inviteeEmail);
        } catch (RestClientException ex) {
            log.error("Failed to send invitation email to {}", inviteeEmail, ex);
            throw new IllegalStateException("Could not send invitation email", ex);
        }
    }
}