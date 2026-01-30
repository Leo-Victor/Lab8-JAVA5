package com.poly.Lab8.interceptor;

import com.poly.Lab8.entity.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user"); // Lấy object Account từ session

        // 1. Kiểm tra chưa đăng nhập
        if (user == null) {
            session.setAttribute("secureUri", request.getRequestURI());
            response.sendRedirect("/login?error=Vui long dang nhap!");
            return false;
        }

        // 2. Kiểm tra quyền Admin (NÂNG CẤP THÊM ĐOẠN NÀY)
        String uri = request.getRequestURI(); // Lấy đường dẫn người dùng đang muốn vào

        // Nếu đường dẫn bắt đầu bằng /admin/ VÀ user không phải là admin
        if (uri.startsWith("/admin/") && !user.isAdmin()) {
            // Chuyển hướng về trang lỗi hoặc trang chủ kèm thông báo
            response.sendRedirect("/login?error=Ban khong co quyen truy cap Admin!");
            return false; // Chặn lại
        }

        return true; // Cho qua
    }
}