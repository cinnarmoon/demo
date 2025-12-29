package com.esf.controller;

import com.esf.mapper.ChargeMapper;
import com.esf.mapper.RecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
public class RecordController {

    @Autowired
    private RecordMapper recordMapper;

    @Autowired
    private ChargeMapper chargeMapper;

    // ================== 租赁业务 ==================

    /**
     * 【新增】租赁记录列表页
     * 访问地址: http://localhost:8080/rent/list
     */
    @GetMapping("/rent/list")
    public String listRents(Model model) {
        // 调用 Mapper 查询视图 view_rent_detail
        List<Map<String, Object>> records = recordMapper.findAllRecords();

        // 传递给前端
        model.addAttribute("records", records);

        return "rent_list"; // 需要新建 rent_list.html
    }

    @GetMapping("/rent/form")
    public String showRentForm() {
        return "rent_handle";
    }

    @PostMapping("/rent/submit")
    public String submitRent(
            @RequestParam("houseId") Integer houseId,
            @RequestParam("userId") Integer userId,
            @RequestParam("rentDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate rentDate,
            @RequestParam("returnDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate returnDate
    ) {
        recordMapper.insertRentRecord(houseId, userId, rentDate, returnDate);
        // 提交成功后，跳回租赁列表查看结果
        return "redirect:/rent/list";
    }

    // ================== 收费业务 ==================

    @GetMapping("/charge/list")
    public String listCharges(Model model) {
        List<Map<String, Object>> charges = chargeMapper.findAllCharges();
        model.addAttribute("charges", charges);
        return "charge_list";
    }

    @GetMapping("/charge/form")
    public String showChargeForm() {
        return "charge_add";
    }

    @PostMapping("/charge/submit")
    public String submitCharge(
            @RequestParam("recordId") Integer recordId,
            @RequestParam("amount") Double amount,
            @RequestParam("desc") String desc
    ) {
        recordMapper.insertCharge(recordId, amount, desc);
        return "redirect:/charge/list";
    }
    @GetMapping("/rent/return/{id}")
    public String returnHouse(@org.springframework.web.bind.annotation.PathVariable("id") Integer id) {
        // 1. 调用 Mapper，把实际归还日期设为 今天 (LocalDate.now())
        // 2. 数据库触发器会自动把房子状态改为 '未租'
        recordMapper.updateReturnDate(id, LocalDate.now());

        // 3. 重定向回列表页刷新
        return "redirect:/rent/list";
    }
}