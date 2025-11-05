package moewage.com.isme.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // Lấy địa chỉ người gửi từ application.properties
    @Value("${app.mail.sender}")
    private String senderEmail;

    public String sendSimpleEmail(String toEmail, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        
        try {
            message.setFrom(senderEmail);
            message.setTo(toEmail);
            message.setSubject(subject);
            message.setText(body);
            
            mailSender.send(message);
            return "Email sent successfully to: " + toEmail;
            
        } catch (Exception e) {
            e.printStackTrace();
            // Trong môi trường dev, in lỗi ra console để debug
            return "Failed to send email. Error: " + e.getMessage();
        }
    }
}