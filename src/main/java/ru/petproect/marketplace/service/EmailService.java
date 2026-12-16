package ru.petproect.marketplace.service;

import jakarta.mail.internet.MimeMessage;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Log4j2
@Service
public class EmailService {
    @Autowired
    private JavaMailSender gmailSender;
    @Value("${spring.mail.username}")
    private String from;

    public void sendVerificationEmail(String email, String verificationToken) {
        String subject = "Email Verification";
        String path = "/req/signup/verify";
        String message = "Нажмите на кнопку для верификации вашей почты";
        sendEmail(email, verificationToken, subject, path, message);
    }

    public void sendForgotPasswordEmail(String email, String resetToken) {
        String subject = "Forgot Password";
        String path = "/добавить урл обработки ошибки";
        String message = "Нажмите кнопку для сброса пароля";
        sendEmail(email, resetToken, subject, path, message);
    }

    public void sendEmail(String email, String verificationToken, String subject, String path, String message) {
        try {
            String actionUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path(path)
                    .queryParam("token", verificationToken)
                    .toUriString();

            String content = """
                        <div style="font-family: Arial, sans-serif; max-width: 600px; margin: auto; padding: 20px; border-radius: 8px; background-color: #f9f9f9; text-align: center;">
                            <h2 style="color: #333;">%s</h2>
                            <p style="font-size: 16px; color: #555;">%s</p>
                            <a href="%s" style="display: inline-block; margin: 20px 0; padding: 10px 20px; font-size: 16px; color: #fff; background-color: #007bff; text-decoration: none; border-radius: 5px;">Proceed</a>
                            <p style="font-size: 14px; color: #777;">Or copy and paste this link into your browser:</p>
                            <p style="font-size: 14px; color: #007bff;">%s</p>
                            <p style="font-size: 12px; color: #aaa;">This is an automated message. Please do not reply.</p>
                        </div>
                    """.formatted(subject, message, actionUrl, actionUrl);

            MimeMessage mime = gmailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mime, true);

            helper.setFrom(from);
            helper.setTo(email);
            helper.setSubject(subject);
            helper.setText(content, true);
            gmailSender.send(mime);

        } catch (Exception e) {
            log.error("не удалось отправить сообщение {}", email, e);
        }
    }


}
