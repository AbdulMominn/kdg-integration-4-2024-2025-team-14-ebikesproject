package be.kdg.integration4.evalebike.service;

import be.kdg.integration4.evalebike.domain.Log;
import be.kdg.integration4.evalebike.domain.LogSeverity;
import be.kdg.integration4.evalebike.domain.LogType;
import be.kdg.integration4.evalebike.domain.User;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MailService {
    private static final Logger logger = LoggerFactory.getLogger(MailService.class);
    private final JavaMailSender mailSender;
    private final LogService logService;
    private final UserService userService;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public MailService(JavaMailSender mailSender, LogService logService, UserService userService) {
        this.mailSender = mailSender;
        this.logService = logService;
        this.userService = userService;
    }

    /**
     * Sends an email. Automatically determines whether it is plain text or HTML.
     *
     * @param to      the recipient's email address
     * @param subject the subject of the email
     * @param body    the body of the email (HTML or plain text)
     * @param isHtml  true if the body is HTML, false for plain text
     */
    public void sendEmail(String to, String subject, String body, boolean isHtml) {
        Authentication authentication = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();

        System.out.println("Sending email...");
        System.out.println("From: " + fromEmail);
        System.out.println("To: " + to);
        System.out.println("Subject: " + subject);
        try {
            if (isHtml) {
                // Sending HTML email
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(message, true);
                helper.setFrom(fromEmail);
                helper.setTo(to);
                helper.setSubject(subject);
                helper.setText(body, true); // true enables HTML content

                mailSender.send(message);
                logger.info("HTML email sent successfully to {}", to);
            } else {
                // Sending plain text email
                SimpleMailMessage message = new SimpleMailMessage();
                message.setFrom(fromEmail);
                message.setTo(to);
                message.setSubject(subject);
                message.setText(body);

                mailSender.send(message);
                logger.info("Plain text email sent successfully to {}", to);
            }


            logService.save(new Log("MailService.class", "Successfully sent an email \"" + subject + "\" to " + to,
                    LocalDateTime.now(), LogSeverity.INFO, LogType.INFO,
                    userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));

        } catch (MailException | MessagingException e) {
            logger.error("Failed to send email to {}: {}", to, e.getMessage(), e);

            User user = null;
            if (authentication != null && authentication.getPrincipal() instanceof User) {
                user = (User) authentication.getPrincipal();
            }
            logService.save(new Log("MailService.class", "Failed to send an email \"" + subject + "\" to " + to,
                    LocalDateTime.now(), LogSeverity.INFO, LogType.ERROR,
                    userService.getCurrentUser() != null ? userService.getCurrentUser().getEmail() : null));

        }
    }
}
