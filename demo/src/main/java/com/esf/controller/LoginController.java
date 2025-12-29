package com.esf.controller;

import com.esf.entity.Admin;
import com.esf.mapper.AdminMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private AdminMapper adminMapper;

    // 1. 显示登录页面
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // 指向 login.html
    }

    // 2. 处理登录提交
    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {

        // 去数据库查
        Admin admin = adminMapper.login(username, password);

        if (admin != null) {
            // 登录成功！把 admin 对象存入 Session，这就相当于发了“通行证”
            session.setAttribute("loginUser", admin);
            // 跳回首页
            return "redirect:/";
        } else {
            // 登录失败
            model.addAttribute("msg", "用户名或密码错误！");
            return "login"; // 回到登录页并显示错误信息
        }
    }

    // 3. 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // 销毁 Session（撕毁通行证）
        session.invalidate();
        return "redirect:/login";
    }
}