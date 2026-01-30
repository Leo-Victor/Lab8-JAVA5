package com.poly.Lab8.config;

import com.poly.Lab8.interceptor.AuthInterceptor;
import com.poly.Lab8.interceptor.GlobalInterceptor;
import com.poly.Lab8.interceptor.LogInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
    @Autowired GlobalInterceptor global;
    @Autowired AuthInterceptor auth;
    @Autowired
    LogInterceptor log; // <--- Tiêm LogInterceptor

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 1. Global Interceptor (Menu)
        registry.addInterceptor(global)
                .addPathPatterns("/**")
                .excludePathPatterns("/assets/**");

        // 2. Auth Interceptor (Bảo mật)
        registry.addInterceptor(auth)
                .addPathPatterns("/mailer/**", "/admin/**");

        // 3. Log Interceptor (Ghi nhật ký - BÀI 6)
        // Chỉ ghi log với những trang quan trọng (giống Auth)
        registry.addInterceptor(log)
                .addPathPatterns("/mailer/**", "/admin/**");
    }
}