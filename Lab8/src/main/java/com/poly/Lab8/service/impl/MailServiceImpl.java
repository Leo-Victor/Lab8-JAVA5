package com.poly.Lab8.service.impl;

import com.poly.Lab8.model.MailInfo;
import com.poly.Lab8.service.interfaces.MailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class MailServiceImpl implements MailService{
    @Autowired
    JavaMailSender sender;

    List<MailInfo> list = new ArrayList<>(); // Hàng đợi

    public void send(MailInfo mail) throws MessagingException {
        MimeMessage message = sender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "utf-8");
        helper.setFrom(mail.getFrom());
        helper.setTo(mail.getTo());
        helper.setSubject(mail.getSubject());
        helper.setText(mail.getBody(), true);
        sender.send(message);
    }

    @Override
    public void send(String to, String subject, String body) throws MessagingException {

    }

    @Override
    public void queue(MailInfo mail) {

    }

    public void queue(String to, String subject, String body) {
        list.add(new MailInfo(to, subject, body));
    }

    @Scheduled(fixedDelay = 5000) // Chạy mỗi 5 giây
    public void run() {
        while (!list.isEmpty()) {
            MailInfo mail = list.remove(0);
            try {
                this.send(mail);
                System.out.println("Đã gửi mail: " + mail.getTo());
            } catch (Exception e) {
                System.out.println("Lỗi gửi mail: " + e.getMessage());
            }
        }
    }
}