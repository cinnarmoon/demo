package com.esf.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 检查 Session 里有没有 "loginUser"
        HttpSession session = request.getSession();
        Object admin = session.getAttribute("loginUser");

        if (admin == null) {
            // 没登录，拦截下来，踢回登录页
            response.sendRedirect("/login");
            return false;
        }
        // 已登录，放行
        return true;
    }
}