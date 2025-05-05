package be.kdg.integration4.evalebike.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class MailService {
    private static final Logger logger = LoggerFactory.getLogger(MailService.class);
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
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
        } catch (MailException | MessagingException e) {
            logger.error("Failed to send email to {}: {}", to, e.getMessage(), e);
        }
    }
}
