package moewage.com.isme.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import moewage.com.isme.dto.request.EmailRequest;
import moewage.com.isme.service.EmailService;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest request) {
        
        String result = emailService.sendSimpleEmail(
                request.getTo(),
                request.getSubject(),
                request.getBody()
        );
        
        // Trả về thông báo thành công hoặc thất bại
        if (result.startsWith("Email sent")) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }
}