package com.poly.Lab8.service.interfaces;

import com.poly.Lab8.model.MailInfo;
import jakarta.mail.MessagingException;

public interface MailService {
    void send(MailInfo mail) throws MessagingException;
    void send(String to, String subject, String body) throws MessagingException;

    // Phần Queue (Bài 3)
    void queue(MailInfo mail);
    void queue(String to, String subject, String body);
}