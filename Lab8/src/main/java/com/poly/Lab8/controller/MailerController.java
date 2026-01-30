package com.poly.Lab8.controller;

import com.poly.Lab8.service.interfaces.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MailerController {
    @Autowired
    MailService mailer;

    @GetMapping("/mailer")
    public String form() {
        return "mailer";
    }

    @PostMapping("/mailer")
    public String send(Model model,
                       @RequestParam("txtTo") String to,      // <--- Sửa "to" thành "txtTo"
                       @RequestParam("txtSubject") String subject, // <--- Sửa "subject" thành "txtSubject"
                       @RequestParam("txtBody") String body) { // <--- Sửa "body" thành "txtBody"
        try {
            // Sử dụng queue để gửi ngầm
            mailer.queue(to, subject, body);
            model.addAttribute("message", "Email đã được thêm vào hàng đợi!");
        } catch (Exception e) {
            model.addAttribute("message", "Lỗi: " + e.getMessage());
        }
        return "mailer";
    }
}