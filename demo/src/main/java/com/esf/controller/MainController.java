package com.esf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    /**
     * 系统首页
     * 访问 http://localhost:8080/ 时，跳转到 index.html
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }
}