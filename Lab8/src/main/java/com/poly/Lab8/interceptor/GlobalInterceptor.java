package com.poly.Lab8.interceptor;

import com.poly.Lab8.dao.CategoryDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class GlobalInterceptor implements HandlerInterceptor {
    @Autowired
    CategoryDAO dao; // Tiêm DAO vào để lấy dữ liệu thật

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        // Lấy danh sách loại hàng từ DB và gửi ra mọi trang web
        request.setAttribute("categories", dao.findAll());
    }
}