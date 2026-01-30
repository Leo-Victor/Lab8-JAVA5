package com.poly.Lab8.interceptor;

import com.poly.Lab8.entity.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Date;

@Component
public class LogInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user");

        // Chỉ log nếu người dùng đã đăng nhập
        if (user != null) {
            System.out.println("------------------------------------------------");
            System.out.println("ADMIN ACCESS LOG:");
            System.out.println("User: " + user.getFullname() + " (" + user.getUsername() + ")");
            System.out.println("Time: " + new Date());
            System.out.println("URI:  " + request.getRequestURI());
            System.out.println("------------------------------------------------");
        }
        return true;
    }
}
