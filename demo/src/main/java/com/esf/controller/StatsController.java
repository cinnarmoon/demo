package com.esf.controller;

import com.esf.mapper.StatsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class StatsController {

    @Autowired
    private StatsMapper statsMapper;

    /**
     * 统计报表页
     * 访问 http://localhost:8080/stats/view
     */
    @GetMapping("/stats/view")
    public String showStats(Model model) {
        // 1. 调用存储过程 Proc_CountRentedHouses
        List<Map<String, Object>> stats = statsMapper.getRentStats();

        // 2. 传递给前端
        model.addAttribute("stats", stats);

        // 3. 返回 report.html
        return "report";
    }
}