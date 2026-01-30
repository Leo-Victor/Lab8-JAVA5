package com.poly.Lab8.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String index() {
        return "index";
    }

    // Trang Admin (cần đăng nhập mới vào được)
    @RequestMapping("/admin/index")
    public String admin() {
        return "admin/index";
    }
}
