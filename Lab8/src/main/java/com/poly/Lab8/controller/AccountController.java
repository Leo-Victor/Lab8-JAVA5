package com.poly.Lab8.controller;

import com.poly.Lab8.dao.AccountDAO;
import com.poly.Lab8.entity.Account;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AccountController {
    @Autowired
    AccountDAO dao; // Dùng DAO để check user trong DB

    @GetMapping("/login")
    public String form(@RequestParam(value = "error", required = false) String error, Model model) {
        model.addAttribute("message", error);
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        HttpSession session, Model model) {
        try {
            Account user = dao.findById(username).get(); // Tìm trong DB
            if (!user.getPassword().equals(password)) {
                model.addAttribute("message", "Sai mật khẩu!");
                return "login";
            }

            // Login thành công -> Lưu vào Session
            session.setAttribute("user", user);

            // Quay lại trang cũ nếu có
            Object secureUri = session.getAttribute("secureUri");
            if (secureUri != null) return "redirect:" + secureUri;

            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("message", "Tài khoản không tồn tại!");
            return "login";
        }
    }

    @RequestMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
