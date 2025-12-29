package com.esf.controller;

import com.esf.entity.User;
import com.esf.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/user") // 公共前缀 /user
public class UserController {

    @Autowired
    private UserMapper userMapper;

    /**
     * 1. 租客列表页
     * 访问: http://localhost:8080/user/list
     */
    @GetMapping("/list")
    public String list(Model model) {
        List<User> users = userMapper.findAll();
        model.addAttribute("users", users);
        return "user_list"; // 对应 templates/user_list.html
    }

    /**
     * 2. 显示“新增租客”表单
     */
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("user", new User());
        return "user_form"; // 对应 templates/user_form.html
    }

    /**
     * 3. 显示“编辑租客”表单
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        User user = userMapper.findById(id);
        model.addAttribute("user", user);
        return "user_form"; // 复用表单
    }

    /**
     * 4. 保存租客 (新增或修改)
     */
    @PostMapping("/save")
    public String save(User user) {
        if (user.getUserId() == null) {
            // ID为空 -> 新增
            userMapper.insert(user);
        } else {
            // ID不为空 -> 修改
            userMapper.update(user);
        }
        return "redirect:/user/list";
    }

    /**
     * 5. 删除租客
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        try {
            userMapper.deleteById(id);
        } catch (Exception e) {
            System.out.println("删除失败：该租客可能存在租赁记录(外键约束)。");
        }
        return "redirect:/user/list";
    }
}