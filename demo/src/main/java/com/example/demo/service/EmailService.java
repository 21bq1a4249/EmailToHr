package com.example.demo.service;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.example.demo.entity.EmailDetails;
import com.example.demo.repo.EmailRepository;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	@Autowired
	
    private JavaMailSender mailSender;

    @Autowired
    private EmailRepository emailRepository;

    public String sendEmailWithAttachment(EmailDetails emailDetails) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            String[] emails = emailDetails.getRecipients().split(",");

            helper.setTo(emails);
            helper.setSubject(emailDetails.getSubject());
            helper.setText(emailDetails.getMessage());

            File file = new File(emailDetails.getAttachmentPath());
            helper.addAttachment(file.getName(), file);

            mailSender.send(message);

            emailRepository.save(emailDetails);

            return "Email sent successfully";

        } catch (Exception e) {
            return "Error while sending email: " + e.getMessage();
        }
    }


}
